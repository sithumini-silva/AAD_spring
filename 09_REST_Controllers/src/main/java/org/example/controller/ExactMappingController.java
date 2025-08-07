package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api")
@RestController
public class ExactMappingController {

    @GetMapping
    public String hello() {
        return "Hello";
    }

    @GetMapping("hello")
    public String hello2() {
        return "Hello2";
    }

    @GetMapping("hello/three")
    public String hello3() {
        return "Hello3";
    }

    @GetMapping("hello/three/four")
    public String hello4() {
        return "Hello4";
    }
}
