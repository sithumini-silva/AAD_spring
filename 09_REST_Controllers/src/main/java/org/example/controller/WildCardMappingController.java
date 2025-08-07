package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("wild")
public class WildCardMappingController {

    @GetMapping("*/wild")
    public String wildCardMapping() {
        return "Wild Card";
    }

    @GetMapping("hello/*/*")
    public String wildCardMapping2() {
        return "Wild Card 2";
    }
}
