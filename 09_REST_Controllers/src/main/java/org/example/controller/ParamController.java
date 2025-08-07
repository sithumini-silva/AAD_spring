package org.example.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("param")
public class ParamController {

    @GetMapping(params = {"id"})
    public String parms(@RequestParam("id") String id) {
        return "Id: " + id;
    }

    @GetMapping(params = {"id","name"})
    public String parms2(@RequestParam("id") String id, @RequestParam("name") String name) {
        return "Id:" + id + "  Name:" + name;
    }

    @GetMapping(path = "{code}", params = {"id","name"})
    public String parms3(@PathVariable("code")String code, @RequestParam("id") String id, @RequestParam("name") String name) {
        return "code: "+ code + "  Id:" + id + "  Name:" + name;
    }
}
