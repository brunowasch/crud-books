package com.livros.crud.exception;

import org.springframework.http.HttpStatus;

public record ExceptionDTOReq(HttpStatus status, String message) {}
