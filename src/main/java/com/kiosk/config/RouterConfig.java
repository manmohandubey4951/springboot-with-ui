package com.kiosk.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;

import com.kiosk.handler.HomeHandler;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;

@Configuration
public class RouterConfig {

    @Bean
    public RouterFunction<?> route(HomeHandler handler) {
        return RouterFunctions
                .route(GET("/home"), handler::home)
                .andRoute(GET("/visitor-check"), handler::visitorCheckIn)
                .andRoute(GET("/visitor-checkout"), handler::visitorCheckOut);
    }
}

