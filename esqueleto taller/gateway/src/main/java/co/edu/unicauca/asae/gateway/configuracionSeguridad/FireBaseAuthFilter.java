package co.edu.unicauca.asae.gateway.configuracionSeguridad;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.stream.Collectors;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.core.io.buffer.DataBuffer;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
public class FireBaseAuthFilter implements GlobalFilter, Ordered{
    private static final String AUTHORIZATION = "Authorization";
    private static final String BEARER = "Bearer ";

    // Cabeceras inyectadas a microservicios internos
    private static final String X_USER_UID = "X-User-UID";
    private static final String X_USER_ROLES = "X-User-Roles";

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }



    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Los preflight CORS (OPTIONS) nunca llevan token y deben pasar sin validacion.
        if (exchange.getRequest().getMethod() == HttpMethod.OPTIONS) {
            return chain.filter(exchange);
        }

        String path = exchange.getRequest().getPath().value();
        if (isPublicPath(path)) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest().getHeaders().getFirst(AUTHORIZATION);
        if (authHeader == null) {
            return unauthorized(exchange);
        }
        if (!authHeader.startsWith(BEARER)) {
            return unauthorized(exchange);
        }

        String token = authHeader.substring(BEARER.length()).trim();
        if (token.isEmpty()) {
            return unauthorized(exchange);
        }

        return Mono.fromCallable(() -> FirebaseAuth.getInstance().verifyIdToken(token))
            .subscribeOn(Schedulers.boundedElastic())
            .flatMap(decodedToken -> {
                String uid = decodedToken.getUid();
                String roles = extractRoles(decodedToken);
                ServerWebExchange mutatedExchange = exchange.mutate()
                    .request(builder -> builder.headers(headers -> {
                        headers.set(X_USER_UID, uid);
                        if (roles != null && !roles.isBlank()) {
                            headers.set(X_USER_ROLES, roles);
                        }
                    }))
                    .build();

                return chain.filter(mutatedExchange);
            })
            .onErrorResume(FirebaseAuthException.class, error -> unauthorized(exchange))
            .onErrorResume(RuntimeException.class, error -> unauthorized(exchange));
    }

    private boolean isPublicPath(String path) {
        return path.startsWith("/api/auth/user")
            || path.startsWith("/api/auth/authen")
            || path.startsWith("/api/clientes");
    }

    private String extractRoles(FirebaseToken decodedToken) {
        Object rolesClaim = decodedToken.getClaims().get("roles");
        if (rolesClaim instanceof Collection<?>) {
            Collection<?> roles = (Collection<?>) rolesClaim;
            return roles.stream().map(String::valueOf).collect(Collectors.joining(","));
        }
        if (rolesClaim instanceof String) {
            return (String) rolesClaim;
        }
        return null;
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        String message = "Validacion desde Gateway, Token faltante";
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().setContentType(MediaType.TEXT_PLAIN);
        return exchange.getResponse().writeWith(Mono.just(buffer));
    }

    // No se valida permiso aqui; solo se inyectan cabeceras si existen roles.
}
