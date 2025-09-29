package com.momoio.gateway.domain;

import org.springframework.http.HttpStatus;

import java.util.Map;

/**
 * @author Momo
 * @version 1.0
 * @email momosunshine5@gmail.com
 * @since 29.09.25
 */
public record Response (String time, int code, String path, HttpStatus status, String message, String exception, Map<?, ?> data) {}