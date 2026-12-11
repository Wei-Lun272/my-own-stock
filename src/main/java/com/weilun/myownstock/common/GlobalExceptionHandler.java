package com.weilun.myownstock.common;


import com.weilun.myownstock.auth.InvalidCredentialsException;
import com.weilun.myownstock.auth.InvalidRefreshTokenException;
import com.weilun.myownstock.auth.UsernameAlreadyExistsException;
import com.weilun.myownstock.common.dto.ErrorRes;
import com.weilun.myownstock.household.HouseholdNotFoundException;
import com.weilun.myownstock.storage.CategoryNotFoundException;
import com.weilun.myownstock.storage.StorageNotFoundException;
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
                .body(new ErrorRes("invalid_credentials", e.getMessage()));
    }

    // 處理沒有儲藏區/權限例外
    @ExceptionHandler(StorageNotFoundException.class)
    public ResponseEntity<ErrorRes> handleStorageNotFound(StorageNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorRes("storage_not_found", e.getMessage()));
    }

    // 處理沒有居住地/權限例外
    @ExceptionHandler(HouseholdNotFoundException.class)
    public ResponseEntity<ErrorRes> handleHouseholdNotFound(HouseholdNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorRes("household_not_found", e.getMessage()));
    }

    // 處理 refresh token 過期與撤銷
    @ExceptionHandler(InvalidRefreshTokenException.class)
    public ResponseEntity<ErrorRes> handleInvalidRefreshToken(InvalidRefreshTokenException e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorRes("invalid_refresh_token", e.getMessage()));
    }

    // 處理沒有分類例外
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorRes> handleCategoryNotFound(CategoryNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorRes("category_not_found", e.getMessage()));
    }
}
