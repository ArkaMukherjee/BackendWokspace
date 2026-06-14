package com.example.springboot.drools.controller;

import com.example.springboot.drools.model.Employee;
import com.example.springboot.drools.model.PayScale;
import com.example.springboot.drools.services.DroolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DroolController {

    @Autowired
    private DroolService droolService;

    @GetMapping("/liveness")
    public String hello() {
        return "Hello World";
    }

    @PostMapping("/get-payScale")
    public ResponseEntity<PayScale> getRate(@RequestBody Employee request) {
        final PayScale payScale = droolService.getPayScale(request);
        return new ResponseEntity<>(payScale, HttpStatus.OK);
    }
}
