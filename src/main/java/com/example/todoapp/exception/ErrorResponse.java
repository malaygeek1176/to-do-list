package com.example.todoapp.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

    int status;
    String error;
    String message;
    LocalDateTime timeStamp;

    public ErrorResponse(int i, String notFound, String message, LocalDateTime now) {
    }
}
