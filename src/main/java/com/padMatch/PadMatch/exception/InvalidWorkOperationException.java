package com.padMatch.PadMatch.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(code = HttpStatus.BAD_REQUEST)
public class InvalidWorkOperationException extends RuntimeException{
    public InvalidWorkOperationException(String m){
        super(m);
    }
}
