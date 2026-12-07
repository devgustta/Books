package com.example.Books.Repository.Enumeration;

public enum StatusAccount {

    ACTIVE(1),
    INACTICE(2),
    SUSPENDED(3),
    BANNED(4);

    private int value;

    StatusAccount(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
