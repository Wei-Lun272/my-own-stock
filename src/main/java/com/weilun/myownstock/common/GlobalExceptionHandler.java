package com.weilun.myownstock.common;


import com.weilun.myownstock.auth.InvalidCredentialsException;
import com.weilun.myownstock.auth.UsernameAlreadyExistsException;
import com.weilun.myownstock.common.dto.ErrorRes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 處理帳號已存在例外（含子類別）
    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ErrorRes> handleUsernameExists(UsernameAlreadyExistsException e) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorRes("username_taken", e.getMessage()));
    }

    // 處理無效憑證例外
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorRes> handleInvalidCredentials(InvalidCredentialsException e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorRes("Invalid_credentials", e.getMessage()));
    }
}
