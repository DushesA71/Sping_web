package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorResponse (int status,
                             String message,
                             LocalDateTime timestamp){
}
