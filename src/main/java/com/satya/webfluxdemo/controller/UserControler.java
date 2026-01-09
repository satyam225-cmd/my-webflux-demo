package com.satya.webfluxdemo.controller;

import com.satya.webfluxdemo.data.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserControler {

    @GetMapping("/")
    public Mono<User> getUser() {
        log.info("in get user.......");
        return Mono.just(User.builder().id("1").name("Satya").build());


    }
}
