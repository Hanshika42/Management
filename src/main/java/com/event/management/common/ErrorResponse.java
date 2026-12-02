package com.event.management.common;

import java.util.map;
import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp,
int status,
String error,
String message,
Map<String, String> validationErrors){}
