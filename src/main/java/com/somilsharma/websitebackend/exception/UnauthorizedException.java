package com.somilsharma.websitebackend.exception;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException() {
        super("Invalid or missing API key");
    }

}
