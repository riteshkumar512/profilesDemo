package com.example.profilesDemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @Value("${api.welcome.message}")
    private String message;

    @Value("${api.welcome.code}")
    private Integer code;

    @Value("${api.welcome.users}")
    private List<String> names;

    @GetMapping("/greet")
    public ResponseEntity<String> greet(){
        System.out.println(names);
        return ResponseEntity.ok(message + " : "+ code);
    }
}
