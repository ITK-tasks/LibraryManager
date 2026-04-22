package com.itk.LibraryManager.exception;

import com.itk.LibraryManager.dto.ErrorResponse;
import com.itk.LibraryManager.dto.ValidationErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException ex, HttpServletRequest request) {
        log.warn(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, ex.getMessage(), request.getRequestURI()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidation(MethodArgumentNotValidException ex,
                                                                    HttpServletRequest request) {
        log.warn(ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
        return ResponseEntity.badRequest().body(new ValidationErrorResponse(
                400, "Ошибка валидации", request.getRequestURI(), errors));
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMediaType(HttpMediaTypeNotSupportedException ex,
                                                         HttpServletRequest request) {
        log.warn(ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
                .body(new ErrorResponse(415, "Content-Type должен быть application/json",
                        request.getRequestURI()));
    }



    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
            HttpServletRequest request) {
        log.warn("JSON parse error: {}", ex.getMessage());
        StringBuilder sb = new StringBuilder( "Неверный формат данных.");
        if (ex.getMessage().contains("LocalDate")) {
            sb.append("Поле 'publicationYear' должно быть в формате ГГГГ-ММ-ДД (например, 2024-12-31)");
        } else {
            sb.append("Проверьте формат отправляемых данных");
        }
        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, sb.toString(), request.getRequestURI()));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex,
                                                            HttpServletRequest request) {
        log.warn(ex.getMessage());
        String fieldName = ex.getName();
        String requiredType;
        if (ex.getRequiredType() != null) {
            requiredType = ex.getRequiredType().getSimpleName();
        } else {
            requiredType = "unknown";
        }
        String message = String.format("Параметр '%s' имеет неверный тип. Ожидается: %s", fieldName, requiredType
        );
        return ResponseEntity.badRequest().body(new ErrorResponse(
                400, message, request.getRequestURI()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleOther(Exception ex, HttpServletRequest request) {
        log.warn(ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500,"Внутренняя ошибка сервера",
                        request.getRequestURI()));
    }
}