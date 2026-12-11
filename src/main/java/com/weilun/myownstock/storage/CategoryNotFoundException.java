package com.weilun.myownstock.storage;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException() {
        super("此分類不存在");
    }
}
