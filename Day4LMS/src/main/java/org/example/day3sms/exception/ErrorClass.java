package org.example.day3sms.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@Getter
@AllArgsConstructor
public class ErrorClass {
    private int status;
    private String message;
    private Map<String,String> errors;
}
