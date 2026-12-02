package com.fashionaicommerce.backend.presentation.exception;

import com.fashionaicommerce.backend.domain.exception.InvalidProductException;
import com.fashionaicommerce.backend.domain.exception.ProductNotFoundException;
import com.fashionaicommerce.backend.presentation.payload.ApiError;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Locale;

@RestControllerAdvice
class ApiExceptionHandler {

    private final MessageSource messages;

    ApiExceptionHandler(MessageSource messages) {
        this.messages = messages;
    }

    @ExceptionHandler(InvalidProductException.class)
    ResponseEntity<ApiError> handleInvalidProduct(InvalidProductException exception, Locale locale) {
        String key = switch (exception.reason()) {
            case INVALID_NAME -> "product.invalid-name";
            case INVALID_PRICE -> "product.invalid-price";
        };
        return error(HttpStatus.BAD_REQUEST, key, locale);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    ResponseEntity<ApiError> handleMissingProduct(ProductNotFoundException exception, Locale locale) {
        return error(HttpStatus.NOT_FOUND, "product.not-found", locale, exception.productId());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ApiError> handleUnreadableBody(Locale locale) {
        return error(HttpStatus.BAD_REQUEST, "request.invalid-body", locale);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    ResponseEntity<ApiError> handleInvalidParameter(MethodArgumentTypeMismatchException exception, Locale locale) {
        return error(HttpStatus.BAD_REQUEST, "request.invalid-parameter", locale, exception.getName());
    }

    private ResponseEntity<ApiError> error(HttpStatus status, String key, Locale locale, Object... arguments) {
        return ResponseEntity.status(status).body(new ApiError(key, messages.getMessage(key, arguments, locale)));
    }
}
