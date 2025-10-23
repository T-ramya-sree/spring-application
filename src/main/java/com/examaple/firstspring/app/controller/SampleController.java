package com.examaple.firstspring.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/demo/apis")
public class SampleController {
    @GetMapping("/sample1")
    public String sample1(){
        return "this is sample api";
    }
    public String sample2(){
        return "this is sample api1";
    }

}
