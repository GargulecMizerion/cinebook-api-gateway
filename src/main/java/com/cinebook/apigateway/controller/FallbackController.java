package com.cinebook.apigateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @ResponseStatus(HttpStatus.I_AM_A_TEAPOT)
    @RequestMapping("/booking")
    public Mono<?> bookingFallback() {
        return Mono.just("Usługa rezerwacji biletów jest tymczasowo niemożliwa.");
    }
}
