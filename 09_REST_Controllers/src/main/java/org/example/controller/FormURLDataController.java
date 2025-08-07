package org.example.controller;

import org.example.dto.UserDTO;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("form")
public class FormURLDataController {

//                ---  using params (1st way) ---
//    @PostMapping(params = {"uid","uname","uaddress"})
//    public String saveUser(@RequestParam("uid") String id, @RequestParam("uname") String name, @RequestParam("uaddress") String address) {
//        return "Id:" + id + "  Name:" + name + "  Address:" + address;
//    }


//                ---  All (2nd way)  ---
//    @PostMapping("save")
//    public String saveUser(@RequestParam Map<String, String> formData) {
//        for (Map.Entry<String, String> entry : formData.entrySet()) {
//            System.out.println(entry.getKey() + " " + entry.getValue());
//        }
//        return "success";
//    }

//                ---  using dto (3rd way)  ---
    @PostMapping("save")
    public String saveUser(@ModelAttribute UserDTO userDTO) {
        System.out.println(userDTO);

        System.out.println(userDTO.getuId());
        System.out.println(userDTO.getuName());
        System.out.println(userDTO.getuAddress());
        return "success";
    }

}
