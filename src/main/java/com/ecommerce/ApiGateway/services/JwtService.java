package com.ecommerce.ApiGateway.services;

import com.ecommerce.ApiGateway.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtUtil jwtUtil;

    public boolean validateToken(String token){
        return jwtUtil.validateToken(token);
    }

}
