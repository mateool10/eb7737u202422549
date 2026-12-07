package com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202422549.shared.application.result.Result;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.util.function.Function;

/**
 * Converts a {@link Result} into a {@link ResponseEntity}: the resource on success,
 * or a {@link ProblemDetail} with the HTTP status that matches the error code on failure.
 *
 * @author Jorge Mateo León Naupari
 */
public final class ResponseEntityAssembler {

    private ResponseEntityAssembler() {
    }

    public static <T, R> ResponseEntity<?> toResponseEntityFromResult(Result<T, ApplicationError> result,
                                                                      Function<T, R> toResource,
                                                                      HttpStatus successStatus) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    ResponseEntity.status(successStatus).body(toResource.apply(success.value()));
            case Result.Failure<T, ApplicationError> failure -> toErrorResponse(failure.error());
        };
    }

    public static ResponseEntity<ProblemDetail> toErrorResponse(ApplicationError error) {
        var status = toHttpStatus(error.code());
        var problemDetail = ProblemDetail.forStatusAndDetail(status,
                error.details() != null ? error.details() : error.message());
        problemDetail.setTitle(error.message());
        problemDetail.setProperty("code", error.code());
        return ResponseEntity.status(status).body(problemDetail);
    }

    private static HttpStatus toHttpStatus(String code) {
        if (code.equals("VALIDATION_ERROR")) return HttpStatus.BAD_REQUEST;
        if (code.endsWith("_NOT_FOUND")) return HttpStatus.NOT_FOUND;
        if (code.endsWith("_CONFLICT")) return HttpStatus.CONFLICT;
        if (code.endsWith("RULE_VIOLATION")) return HttpStatus.UNPROCESSABLE_CONTENT;
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
