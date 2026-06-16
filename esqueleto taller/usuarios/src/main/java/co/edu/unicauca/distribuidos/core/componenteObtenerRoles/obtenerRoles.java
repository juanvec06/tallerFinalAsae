package co.edu.unicauca.distribuidos.core.componenteObtenerRoles;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class obtenerRoles extends OncePerRequestFilter {
	private static final String X_USER_UID = "X-User-UID";
	private static final String X_USER_ROLES = "X-User-Roles";
	private static final String ROLE_PREFIX = "ROLE_";

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain) throws ServletException, IOException {
		Collection<GrantedAuthority> authorities = parseAuthorities(request.getHeader(X_USER_ROLES));
		String uid = request.getHeader(X_USER_UID);
        System.out.println("obtenerRoles filter - UID: " + uid + ", Roles: " + authorities);
		if (!authorities.isEmpty()) {
			String principal = (uid == null || uid.isBlank()) ? "gateway-user" : uid;
			UsernamePasswordAuthenticationToken authentication =
				new UsernamePasswordAuthenticationToken(principal, null, authorities);
			SecurityContextHolder.getContext().setAuthentication(authentication);
		} else {
			SecurityContextHolder.clearContext();
		}

		filterChain.doFilter(request, response);
	}

	private Collection<GrantedAuthority> parseAuthorities(String rawRoles) {
		if (rawRoles == null || rawRoles.isBlank()) {
			return List.of();
		}

		return List.of(rawRoles.split(","))
			.stream()
			.map(String::trim)
			.filter(role -> !role.isEmpty())
			.map(role -> role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role)
			.map(SimpleGrantedAuthority::new)
			.collect(Collectors.toList());
	}
}
