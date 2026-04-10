package com.marco.E_wallet.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleAllUncauthErrors (
            Exception ex
    ) {
        logger.error("Error not controlled detected ",ex);

        return buildProblemDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Server Error Intern",
                "Insperate Error ocurred in E-wallet. Try Again later."
        );
    }

    private ProblemDetail buildProblemDetail(
            HttpStatus status,
            String title ,
            String detail
    ) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status,detail);
        pd.setTitle(title);
        pd.setProperty("timestamp", Instant.now());
        pd.setProperty("developer_contact","xg@mail.com");
        return pd;
    }
}
