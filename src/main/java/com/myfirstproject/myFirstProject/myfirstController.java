package com.myfirstproject.myFirstProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class myfirstController {
    @GetMapping("/h")
    String display(){
        return "Hello World!";
    }

    @GetMapping("/phoneNumber")
    int phoneNumber(){
        return 123456789;
    }
}
