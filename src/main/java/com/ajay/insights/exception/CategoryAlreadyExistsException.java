package com.ajay.insights.exception;

public class CategoryAlreadyExistsException extends Throwable {
    public CategoryAlreadyExistsException(String s, String name) {
        super(s);
    }
}
