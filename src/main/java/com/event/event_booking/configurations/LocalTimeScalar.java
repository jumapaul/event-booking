package com.event.event_booking.configurations;

import graphql.language.StringValue;
import graphql.schema.*;
import org.jspecify.annotations.NonNull;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public class LocalTimeScalar {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public static GraphQLScalarType createLocalTimeScalar() {
        return GraphQLScalarType.newScalar()
                .name("LocalTime")
                .description("Custom scalar for handling LocalTime in format 'HH:mm'")
                .coercing(new Coercing<LocalTime, String>() {
                    @Override
                    public String serialize(@NonNull Object dataFetcherResult) {
                        if (dataFetcherResult instanceof LocalTime time) {
                            return FORMATTER.format(time);
                        }

                        throw new CoercingSerializeException("Expected a LocalTime object.");
                    }

                    @Override
                    public LocalTime parseValue(@NonNull Object input) {
                        if (input instanceof String timeStr) {
                            try {
                                return LocalTime.parse(timeStr, FORMATTER);
                            } catch (DateTimeParseException e) {
                                throw new CoercingParseValueException(
                                        "Invalid LocalDate format. Expected 'yyyy-MM-dd'.", e);
                            }
                        }

                        throw new CoercingParseValueException("Expected a String value for LocalDate.");
                    }

                    @Override
                    public LocalTime parseLiteral(Object input) {
                        if (input instanceof StringValue stringValue) {
                            try {
                                return LocalTime.parse(Objects.requireNonNull(stringValue.getValue()), FORMATTER);
                            } catch (DateTimeParseException e) {
                                throw new CoercingParseLiteralException(
                                        "Invalid LocalTime literal. Expected 'HH:mm'.", e);

                            }
                        }

                        throw new CoercingParseLiteralException("Expected a StringValue for LocalTime literal.");
                    }
                })
                .build();
    }
}
