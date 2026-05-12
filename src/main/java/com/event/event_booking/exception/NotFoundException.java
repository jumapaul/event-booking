package com.event.event_booking.exception;

import org.springframework.graphql.execution.ErrorType;

public class NotFoundException extends RuntimeException implements AppGraphQLException {

    public NotFoundException(String message) {
        super(message);
    }

    @Override
    public ErrorType getErrorType() {
        return ErrorType.NOT_FOUND;
    }
}
