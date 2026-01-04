package com.jerressy.taskmaster.exceptions;

public record ErrorResponse(
        String errorMessage,
        int errorCode
) {
}
