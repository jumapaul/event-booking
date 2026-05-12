package com.event.event_booking.configurations;

import graphql.schema.GraphQLScalarType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@Configuration
public class GraphQLScalarConfiguration {

    @Bean
    public GraphQLScalarType localDateTime() {
        return LocalDateTimeScalar.createLocalDateTimeScalar();
    }

    @Bean
    public GraphQLScalarType localDate() {
        return LocalDateScalar.createLocalDateScalar();
    }

    @Bean
    public GraphQLScalarType localTime() {
        return LocalTimeScalar.createLocalTimeScalar();
    }

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        return wiringBuilder -> wiringBuilder
                .scalar(localDateTime())
                .scalar(localDate())
                .scalar(localTime());
    }
}
