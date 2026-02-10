package com.pizza.pizza;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWordController {

    @GetMapping(path = "/hello-piza")

    public String hello() {
        return "Hello Pizza";
    }
}
