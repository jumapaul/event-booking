package com.event.event_booking.configurations;

import graphql.language.StringValue;
import graphql.schema.*;
import org.jspecify.annotations.NonNull;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public class LocalDateTimeScalar {
    private LocalDateTimeScalar() {
        /* This utility class should not be instantiated */
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static GraphQLScalarType createLocalDateTimeScalar() {
        return GraphQLScalarType.newScalar()
                .name("LocalDateTime")
                .description("A custom scalar LocalDate time")
                .coercing(new Coercing<LocalDateTime, String>() {
                    @Override
                    public String serialize(@NonNull Object dataFetcherResult) throws CoercingSerializeException {
                        if (dataFetcherResult instanceof LocalDateTime dateTime) {
                            return FORMATTER.format(dateTime);
                        }

                        throw new CoercingSerializeException("Expected a LocalDateTime object.");
                    }

                    @Override
                    public LocalDateTime parseValue(@NonNull Object input) throws CoercingParseValueException {
                        if (input instanceof String dateTimeStr) {
                            try {
                                return LocalDateTime.parse(dateTimeStr, FORMATTER);
                            } catch (DateTimeParseException e) {
                                throw new CoercingParseValueException(
                                        "Invalid LocalDateTime format. Expected 'yyyy-MM-dd HH:mm'.", e
                                );
                            }
                        }

                        throw new CoercingParseValueException("Expected a String value for LocalDateTime.");
                    }

                    @Override
                    public LocalDateTime parseLiteral(@NonNull Object input) throws CoercingParseValueException {
                        if (input instanceof StringValue stringValue) {
                            try {
                                return LocalDateTime.parse(Objects.requireNonNull(stringValue.getValue()), FORMATTER);
                            } catch (DateTimeParseException e) {
                                throw new CoercingParseLiteralException(
                                        "Invalid LocalDateTime literal. Expected 'yyyy-MM-dd HH:mm'.", e);
                            }
                        }
                        throw new CoercingParseLiteralException("Expected a StringValue for LocalDateTime literal.");
                    }
                })
                .build();
    }
}
