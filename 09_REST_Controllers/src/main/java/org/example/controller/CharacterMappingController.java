package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("char")
public class CharacterMappingController {

    @GetMapping("item/I???")
    public String sayHello() {
        return "sayHello";
    }

    @GetMapping("????/search")
    public String hello() {
        return "hello";
    }
}
