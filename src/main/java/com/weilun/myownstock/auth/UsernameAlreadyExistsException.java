package com.weilun.myownstock.auth;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException() {
        super("此帳號已存在");
    }
    // 保留原始例外
    public UsernameAlreadyExistsException(Throwable e) {
        super("此帳號已存在", e);
    }
}
