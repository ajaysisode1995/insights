package com.ajay.insights.error;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Builder
@Data
@AllArgsConstructor
public class ErrorResponse {
    private int statusCode;
    private String message;
    private boolean success;
    private LocalDateTime dateTime;
}
