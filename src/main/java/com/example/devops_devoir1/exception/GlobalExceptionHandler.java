package com.example.devops_devoir1.exception;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    public record ErrorResponse(String error, String message) { }

    // PARAMS_NOT_VALID : format d'un paramètre d'URL invalide (id, page, limit...)
    @ExceptionHandler({MethodArgumentTypeMismatchException.class,
            ConstraintViolationException.class,
            HandlerMethodValidationException.class,
            MissingServletRequestParameterException.class})
    public ResponseEntity<ErrorResponse> paramsNotValid(Exception e) {
        return build(HttpStatus.BAD_REQUEST, "PARAMS_NOT_VALID",
                "Un paramètre d'URL est invalide");
    }

    // BODY_NOT_VALID : corps invalide ou clé non autorisée
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> bodyFieldsNotValid(MethodArgumentNotValidException e) {
        String details = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + " : " + f.getDefaultMessage())
                .collect(Collectors.joining(" ; "));
        return build(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID", details);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class,
            HttpMediaTypeNotSupportedException.class})
    public ResponseEntity<ErrorResponse> bodyNotReadable(Exception e) {
        return build(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID",
                "Format du corps invalide ou clé non autorisée");
    }

    @ExceptionHandler(BodyNotValidException.class)
    public ResponseEntity<ErrorResponse> bodyNotValid(BodyNotValidException e) {
        return build(HttpStatus.BAD_REQUEST, "BODY_NOT_VALID", e.getMessage());
    }

    // RESOURCE_NOT_FOUND
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFound(ResourceNotFoundException e) {
        return build(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", e.getMessage());
    }

    // PATH_NOT_FOUND
    @ExceptionHandler({NoResourceFoundException.class,
            NoHandlerFoundException.class,
            HttpRequestMethodNotSupportedException.class})
    public ResponseEntity<ErrorResponse> pathNotFound(Exception e) {
        return build(HttpStatus.NOT_FOUND, "PATH_NOT_FOUND",
                "Le chemin demandé n'existe pas, consulter la documentation");
    }

    // SERVER_ERROR
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> serverError(Exception e) {
        log.error("Erreur serveur", e);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "SERVER_ERROR",
                "Erreur côté serveur, réessayer plus tard");
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String code, String message) {
        return ResponseEntity.status(status).body(new ErrorResponse(code, message));
    }
}
