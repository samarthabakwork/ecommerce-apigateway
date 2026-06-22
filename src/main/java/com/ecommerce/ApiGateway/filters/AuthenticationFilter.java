package com.ecommerce.ApiGateway.filters;

import com.ecommerce.ApiGateway.exception.UnauthorizedException;
import com.ecommerce.ApiGateway.services.JwtService;
import com.ecommerce.ApiGateway.validator.RouteValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    public AuthenticationFilter(RouteValidator routeValidator, JwtService jwtService) {
        super(Config.class);
        this.routeValidator = routeValidator;
        this.jwtService = jwtService;
    }

    private final RouteValidator routeValidator;
    private final JwtService jwtService;


    @Override
    public GatewayFilter apply(Config config) {
        return (exchange,chain)->{

            log.info("Gateway received request: {}", exchange.getRequest().getURI());

            if(routeValidator.isSecured.test(exchange.getRequest())){
                String authHeader=exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

                if (authHeader==null || !authHeader.startsWith("Bearer ")){
                    throw new UnauthorizedException("Missing Token");
                }

                String token=authHeader.substring(7);

                jwtService.validateToken(token);

            }

            return chain.filter(exchange);
        };
    }

    public static class Config{

    }
}


