package com.event.event_booking.exception;

import org.springframework.graphql.execution.ErrorType;

public interface AppGraphQLException {
    ErrorType getErrorType();
}
