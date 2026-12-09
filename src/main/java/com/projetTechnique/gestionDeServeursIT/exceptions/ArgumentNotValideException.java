package com.projetTechnique.gestionDeServeursIT.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class ArgumentNotValideException extends RuntimeException {
    public ArgumentNotValideException(String message) {
        super(message);
    }
}
