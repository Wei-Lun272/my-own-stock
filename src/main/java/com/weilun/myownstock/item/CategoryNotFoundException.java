package com.weilun.myownstock.item;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException() {
        super("此分類不存在");
    }
}
