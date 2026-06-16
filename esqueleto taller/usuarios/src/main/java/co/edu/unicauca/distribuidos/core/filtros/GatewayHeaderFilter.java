package co.edu.unicauca.distribuidos.core.filtros;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GatewayHeaderFilter  extends OncePerRequestFilter{

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String headerValue = request.getHeader("X-Gateway-Passed");
        if (headerValue == null || !headerValue.equals("true")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Missing or invalid X-Gateway-Header");
            return;
        }
        filterChain.doFilter(request, response);
    }

}
