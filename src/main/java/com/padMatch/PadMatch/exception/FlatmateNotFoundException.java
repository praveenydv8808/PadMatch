package com.padMatch.PadMatch.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class FlatmateNotFoundException extends RuntimeException {
    public FlatmateNotFoundException(String s) {
    }
}
