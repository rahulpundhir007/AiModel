package com.example.modal.controller;

import com.example.modal.Service.geminiservice;
import com.example.modal.models.usermodel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class geminicontroller {
    private final geminiservice service;
    public geminicontroller(geminiservice service){
        this.service = service;
    }
    @GetMapping("/add")
    public usermodel addRequest(@RequestBody usermodel request){
        return service.addRequest(request);
    }

}
