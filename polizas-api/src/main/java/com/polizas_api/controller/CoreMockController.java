package com.polizas_api.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    @PostMapping("/evento")
    public String evento(@RequestBody Map<String,Object> body){

        System.out.println("Evento enviado al CORE -> " + body);

        return "Evento recibido";
    }
}