package com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202422549.shared.application.result.Result;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.function.Function;

/**
 * Assembler that converts a {@link Result} into a {@link ResponseEntity} with the resource or the translated error.
 *
 * @author Jorge Mateo León Naupari
 */
@Component
public class ResponseEntityAssembler {

    private final ProblemDetailFromApplicationErrorAssembler problemDetailAssembler;

    public ResponseEntityAssembler(ProblemDetailFromApplicationErrorAssembler problemDetailAssembler) {
        this.problemDetailAssembler = problemDetailAssembler;
    }

    /**
     * Converts a result into a response entity.
     *
     * @param result        the {@link Result} of the operation
     * @param toResource    the function that converts the success value into a resource
     * @param successStatus the {@link HttpStatus} used when the result is a success
     * @param <T>           the type of the success value
     * @param <R>           the type of the resource
     * @return the {@link ResponseEntity} with the resource, or with a {@link ProblemDetail} when the result is a failure
     */
    public <T, R> ResponseEntity<?> toResponseEntityFromResult(Result<T, ApplicationError> result,
                                                               Function<T, R> toResource,
                                                               HttpStatus successStatus) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    ResponseEntity.status(successStatus).body(toResource.apply(success.value()));
            case Result.Failure<T, ApplicationError> failure -> toErrorResponse(failure.error());
        };
    }

    /**
     * Converts an application error into a response entity with its problem detail.
     *
     * @param error the {@link ApplicationError} to convert
     * @return the {@link ResponseEntity} with the translated {@link ProblemDetail}
     */
    public ResponseEntity<ProblemDetail> toErrorResponse(ApplicationError error) {
        var problemDetail = problemDetailAssembler.toProblemDetailFromApplicationError(error);
        return ResponseEntity.status(problemDetail.getStatus()).body(problemDetail);
    }
}
