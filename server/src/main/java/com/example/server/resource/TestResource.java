package com.example.server.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author lh
 */
@RestController
@RequestMapping("/test")
public class TestResource {
    @GetMapping("/hello-world")
    public String test(){
        return "hello-world";
    }
}
