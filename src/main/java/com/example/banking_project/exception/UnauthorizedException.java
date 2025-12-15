package com.example.banking_project.exception;

public class UnauthorizedException extends RuntimeException{
    public UnauthorizedException() { super("You are not allowed to perform this"); }
}
