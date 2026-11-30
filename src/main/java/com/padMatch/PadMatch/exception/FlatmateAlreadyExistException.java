package com.padMatch.PadMatch.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.CONFLICT)
public class FlatmateAlreadyExistException extends RuntimeException {
    public FlatmateAlreadyExistException(String s) {
        super(s);
    }
}
