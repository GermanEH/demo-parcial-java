package com.utn.ludoteca.pre_parcial.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private String message;
    private String description;

    public ErrorResponse(String message, String description) {
        this.timestamp = LocalDateTime.now();
        this.message = message;
        this.description = description;
    }
}
