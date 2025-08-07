package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("path")
public class PathVariableController {

    @GetMapping(path = "{id}")
    public String path(@PathVariable("id")String id){
        return id;
    }

    @GetMapping(path = "{name}/{age}")
    public String path2(@PathVariable("name")String name ,@PathVariable("age")int age){
        return "name:" + name + "  age:" + age;
    }

    // kalin id use karala thiyena nisa path segment ekak dunna "customer/"
    @GetMapping(path = "customer/{id:[I][0-9]{3}}")
    public String path3(@PathVariable("id") String id){
        return "id: " + id;
    }

    @GetMapping(path = "item/{code}/branch/{city}")
    public String path4(@PathVariable("code")int code,@PathVariable("city")String city){
        return "code: " + code + "  city: " + city;
    }

    @GetMapping(path = "items/{code:[C][0-9]{3}}/branch/{city}")
    public String path5(@PathVariable("code")String code,@PathVariable("city")String city){
        return "code: " + code + "  city: " + city;
    }
}
