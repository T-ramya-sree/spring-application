package com.examaple.firstspring.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/sample/apis")
public class DemoController {


    @GetMapping("/demo1")
    public String getDemo1(){
        return "This is my first api";

    }
    @GetMapping("/demo2")
    public String getDemo2(){
        return "This is second API";
    }
}
