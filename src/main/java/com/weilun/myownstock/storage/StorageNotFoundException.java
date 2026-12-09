package com.weilun.myownstock.storage;


public class StorageNotFoundException extends RuntimeException {
    public StorageNotFoundException() {
        super("儲藏區不存在");
    }

    public StorageNotFoundException(Throwable e) {
      super("儲藏區不存在", e);
    }
}
