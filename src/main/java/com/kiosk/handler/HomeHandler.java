package com.kiosk.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.springframework.web.reactive.function.server.ServerResponse.temporaryRedirect;
import java.net.URI;

@Component
public class HomeHandler {

    public Mono<ServerResponse> home(ServerRequest request) {
        return temporaryRedirect(URI.create("/kiosk.html")).build();
    }

    public Mono<ServerResponse> visitorCheckIn(ServerRequest request) {
        return temporaryRedirect(URI.create("/checkin.html")).build();
    }
    
    public Mono<ServerResponse> visitorCheckOut(ServerRequest request) {
        return temporaryRedirect(URI.create("/checkout.html")).build();
    }
}
