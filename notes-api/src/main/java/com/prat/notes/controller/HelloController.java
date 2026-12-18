package com.prat.notes.controller;

import com.prat.notes.models.Note;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/sample-note")
    public Note sampleNote()
    {
        return  new Note(1L,"First Note","Testing the browser");
    }
}