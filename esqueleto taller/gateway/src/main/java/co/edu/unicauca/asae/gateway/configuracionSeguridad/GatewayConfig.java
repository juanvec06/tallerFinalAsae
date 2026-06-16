package co.edu.unicauca.asae.gateway.configuracionSeguridad;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("microservicio producto", r -> r
                .path("/api/productos/**")
                .filters(f -> f
                    .addRequestHeader("X-Gateway-Passed", "true"))
                .uri("lb://productos-service") // Load Balanced URI, se resuelve a través de Eureka.
            )
            .route("microservicio usuarios", r -> r
                .path("/api/clientes/**")  // OJO AQUI, se mapeo el microservicio de clientes a la ruta de usuarios, para que el gateway se encargue de enrutarlo correctamente.
                .filters(f -> f
                    .addRequestHeader("X-Gateway-Passed", "true"))
                .uri("lb://usuarios-service") // Load Balanced URI, se resuelve a través de Eureka.
            )
            .route("microservicio autenticacion", r -> r
                .path("/api/auth/**")
                .filters(f -> f
                    .addRequestHeader("X-Gateway-Passed", "true"))
                .uri("lb://auth-service") // Load Balanced URI, se resuelve a través de Eureka.
            )
            .build();
    }
    
}
