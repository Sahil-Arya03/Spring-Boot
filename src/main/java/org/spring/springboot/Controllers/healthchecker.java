package org.spring.springboot.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthchecker {
    @GetMapping("/healthcheck")
    public String healthcheck() {
        return "OK";
    }
}
