package com.abdullah.e_ticaret.library.exaption;

public class MyException extends RuntimeException {
    public String message;
    public MyException(String message) {
        this.message = message;
    }
}
