package com.weilun.myownstock.auth;

public class InvalidRefreshTokenException extends RuntimeException {
    public InvalidRefreshTokenException() {
        super("Refresh Token 無效或已過期");
    }
    public InvalidRefreshTokenException(String msg) {
        super(msg);
    }
}
