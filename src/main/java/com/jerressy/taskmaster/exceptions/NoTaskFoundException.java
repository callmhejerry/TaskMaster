package com.jerressy.taskmaster.exceptions;

public class NoTaskFoundException extends RuntimeException {
    public NoTaskFoundException(Long taskId) {
        super("No task with id " + taskId + " found");
    }
}
