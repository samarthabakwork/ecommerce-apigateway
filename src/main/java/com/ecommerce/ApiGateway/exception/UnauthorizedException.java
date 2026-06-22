package com.ecommerce.ApiGateway.exception;

public class UnauthorizedException  extends RuntimeException{
    public UnauthorizedException(String messsage){
        super(messsage);
    }
}
