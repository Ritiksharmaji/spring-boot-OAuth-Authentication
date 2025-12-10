package com.OAuthAuthentication.OAuthApplication.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GettingsController {

    @GetMapping("/hello")
    public String sayHello(){
        return "hello";
    }
}
