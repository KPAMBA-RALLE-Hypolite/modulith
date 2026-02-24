package com.pkafokam.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class ApiError extends  RuntimeException {
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private List<String> details; // Pour lister les erreurs de validation (ex: "le titre est obligatoire")
}
