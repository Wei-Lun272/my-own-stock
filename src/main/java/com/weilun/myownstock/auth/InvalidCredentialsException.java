package com.weilun.myownstock.auth;

/**
 * 帳號不存在 與 密碼不相符的自定義例外
 * 不特別區分 不存在 與 不相符 ，避免攻擊者可以憑藉錯誤訊息猜中帳號的情況（帳號列舉）
 */
public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("帳號不存在");
    }

    public InvalidCredentialsException(Throwable e) {
        super("帳號不存在", e);
    }
}
