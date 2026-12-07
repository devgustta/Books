package com.example.Books.Exceptions;

public class MediaErrorException extends RuntimeException{

    public MediaErrorException() {
        super("media type not supported!");
    }

    public MediaErrorException(String message) {
        super(message);
    }
}
