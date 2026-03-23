package com.test.jenkinsDemo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String testJenkins(){
        return "Application running : Jenkins";
    }
}
