package com.example.bank_system.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


        @ExceptionHandler(NotFoundException.class)
        @ResponseStatus(HttpStatus.NOT_FOUND)
        public ApiError handleNotFound(
                NotFoundException ex,
                HttpServletRequest request
        ) {

            return new ApiError(
                    404,
                    "Not Found",
                    ex.getMessage(),
                    request.getRequestURI(),
                    LocalDateTime.now()
            );
        }

        @ExceptionHandler(BadRequestException.class)
        @ResponseStatus(HttpStatus.BAD_REQUEST)
        public ApiError handleBadRequest(
                BadRequestException ex,
                HttpServletRequest request
        ) {

            return new ApiError(
                    400,
                    "Bad Request",
                    ex.getMessage(),
                    request.getRequestURI(),
                    LocalDateTime.now()
            );
        }

        @ExceptionHandler(ForbiddenException.class)
        @ResponseStatus(HttpStatus.FORBIDDEN)
        public ApiError handleForbidden(
                ForbiddenException ex,
                HttpServletRequest request
        ) {

            return new ApiError(
                    403,
                    "Forbidden",
                    ex.getMessage(),
                    request.getRequestURI(),
                    LocalDateTime.now()
            );
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        @ResponseStatus(HttpStatus.BAD_REQUEST)
        public ApiError handleValidation(
                MethodArgumentNotValidException ex,
                HttpServletRequest request
        ) {

            String message = ex.getBindingResult()
                    .getFieldError()
                    .getDefaultMessage();

            return new ApiError(
                    400,
                    "Validation Error",
                    message,
                    request.getRequestURI(),
                    LocalDateTime.now()
            );
        }

        @ExceptionHandler(Exception.class)
        @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
        public ApiError handleGeneral(
                Exception ex,
                HttpServletRequest request
        ) {

            return new ApiError(
                    500,
                    "Internal Server Error",
                    ex.getMessage(),
                    request.getRequestURI(),
                    LocalDateTime.now()
            );
        }
}
