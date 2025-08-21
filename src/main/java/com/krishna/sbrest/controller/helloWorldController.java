package com.krishna.sbrest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class helloWorldController {

    //HTTP GET Request
    //http://localhost:8080/gopikrishna

    @GetMapping("/gopikrishna")
    public String helloWorld(){
        return "Hi Gopikrishna";
    }
}
