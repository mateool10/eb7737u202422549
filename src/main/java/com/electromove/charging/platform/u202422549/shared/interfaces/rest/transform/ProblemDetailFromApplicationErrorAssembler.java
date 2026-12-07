package com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Assembler that converts an {@link ApplicationError} into a translated {@link ProblemDetail}.
 *
 * @author Jorge Mateo León Naupari
 */
@Component
public class ProblemDetailFromApplicationErrorAssembler {

    private static final String MESSAGE_PROPERTY = "message";
    private static final String CODE_PROPERTY = "code";

    private final MessageSource messageSource;

    public ProblemDetailFromApplicationErrorAssembler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    /**
     * Converts an application error into a problem detail with the status that matches its code
     * and the message translated to the current locale.
     *
     * @param error the {@link ApplicationError} to convert
     * @return the {@link ProblemDetail} with the status, the translated message and the details
     */
    public ProblemDetail toProblemDetailFromApplicationError(ApplicationError error) {
        var locale = LocaleContextHolder.getLocale();
        var status = toHttpStatus(error.code());
        var message = resolveErrorMessage(error.code(), status, error.message(), locale);
        var detail = error.details() != null ? resolveDetail(error.details(), locale) : message;
        var problemDetail = ProblemDetail.forStatusAndDetail(status, detail);
        problemDetail.setTitle(status.getReasonPhrase());
        problemDetail.setProperty(CODE_PROPERTY, error.code());
        problemDetail.setProperty(MESSAGE_PROPERTY, message);
        return problemDetail;
    }

    /**
     * Maps an application error code to its HTTP status.
     *
     * @param code the application error code
     * @return the {@link HttpStatus} for the code
     */
    public HttpStatus toHttpStatus(String code) {
        if ("VALIDATION_ERROR".equals(code)) return HttpStatus.BAD_REQUEST;
        if (code.endsWith("_NOT_FOUND")) return HttpStatus.NOT_FOUND;
        if (code.endsWith("_CONFLICT")) return HttpStatus.CONFLICT;
        if (code.endsWith("_RULE_VIOLATION")) return HttpStatus.UNPROCESSABLE_CONTENT;
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    private String resolveErrorMessage(String code, HttpStatus status, String defaultMessage, Locale locale) {
        var specificKey = "error.%s.message".formatted(toKebabCase(code));
        var genericKey = "error.%s.message".formatted(toGenericKey(status));
        var genericMessage = messageSource.getMessage(genericKey, null, defaultMessage, locale);
        return messageSource.getMessage(specificKey, null, genericMessage, locale);
    }

    private String resolveDetail(String details, Locale locale) {
        var key = "detail.%s".formatted(toKebabCase(details));
        return messageSource.getMessage(key, null, details, locale);
    }

    private String toGenericKey(HttpStatus status) {
        return switch (status) {
            case BAD_REQUEST -> "validation-error";
            case NOT_FOUND -> "not-found";
            case CONFLICT -> "conflict";
            case UNPROCESSABLE_CONTENT -> "rule-violation";
            default -> "unexpected-error";
        };
    }

    private String toKebabCase(String text) {
        return text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
