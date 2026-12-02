package com.event.management.common.exceptions;

public class EmailDuplicateException extends RuntimeException {
    public EmailDuplicateException(String message){
        super(message);
    }
}