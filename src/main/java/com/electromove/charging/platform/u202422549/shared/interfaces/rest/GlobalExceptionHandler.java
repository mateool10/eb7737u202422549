package com.electromove.charging.platform.u202422549.shared.interfaces.rest;

import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

/**
 * Global exception handler that converts exceptions into translated problem details.
 *
 * @author Jorge Mateo León Naupari
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private final ProblemDetailFromApplicationErrorAssembler problemDetailAssembler;
    private final MessageSource messageSource;

    public GlobalExceptionHandler(ProblemDetailFromApplicationErrorAssembler problemDetailAssembler,
                                  MessageSource messageSource) {
        this.problemDetailAssembler = problemDetailAssembler;
        this.messageSource = messageSource;
    }

    /**
     * Handles bean validation errors of the request body.
     *
     * @param exception the {@link MethodArgumentNotValidException} with the invalid fields
     * @return a 400 response with the translated message of each invalid field
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
        var locale = LocaleContextHolder.getLocale();
        var errors = new LinkedHashMap<String, String>();
        exception.getBindingResult().getFieldErrors().forEach(fieldError ->
                errors.putIfAbsent(fieldError.getField(), messageSource.getMessage(fieldError, locale)));
        var details = errors.entrySet().stream()
                .map(entry -> "%s: %s".formatted(entry.getKey(), entry.getValue()))
                .collect(Collectors.joining("; "));
        var problemDetail = problemDetailAssembler.toProblemDetailFromApplicationError(
                ApplicationError.validationError("request", details));
        problemDetail.setProperty("errors", errors);
        return toResponseEntity(problemDetail);
    }

    /**
     * Handles a request body that cannot be read, such as malformed JSON or an invalid date format.
     *
     * @param exception the {@link HttpMessageNotReadableException}
     * @return a 400 response with the translated message
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleHttpMessageNotReadable(HttpMessageNotReadableException exception) {
        return toResponseEntity(ApplicationError.validationError("request", "Malformed request body"));
    }

    /**
     * Handles invalid arguments raised by the domain or the application layer.
     *
     * @param exception the {@link IllegalArgumentException}
     * @return a 400 response with the translated message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException exception) {
        return toResponseEntity(ApplicationError.validationError("request", exception.getMessage()));
    }

    /**
     * Handles optimistic locking conflicts caused by concurrent updates.
     *
     * @param exception the {@link OptimisticLockingFailureException}
     * @return a 409 response with the translated message
     */
    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ProblemDetail> handleOptimisticLockingFailure(OptimisticLockingFailureException exception) {
        return toResponseEntity(ApplicationError.conflict("Concurrent_Update",
                "The charging station was updated by another request"));
    }

    /**
     * Handles data integrity violations, such as duplicated unique values.
     *
     * @param exception the {@link DataIntegrityViolationException}
     * @return a 409 response with the translated message
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        return toResponseEntity(ApplicationError.conflict("Data_Integrity",
                "The data conflicts with an existing record"));
    }

    /**
     * Handles any other exception. Framework errors keep their own status, such as 404 or 405.
     *
     * @param exception the unexpected {@link Exception}
     * @return the framework error response, or a 500 response with the translated message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleException(Exception exception) {
        if (exception instanceof ErrorResponse errorResponse) {
            return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse.getBody());
        }
        LOGGER.error("Unexpected error", exception);
        return toResponseEntity(ApplicationError.unexpected("request", "An unexpected error occurred"));
    }

    private ResponseEntity<ProblemDetail> toResponseEntity(ApplicationError error) {
        return toResponseEntity(problemDetailAssembler.toProblemDetailFromApplicationError(error));
    }

    private ResponseEntity<ProblemDetail> toResponseEntity(ProblemDetail problemDetail) {
        return ResponseEntity.status(problemDetail.getStatus()).body(problemDetail);
    }
}
