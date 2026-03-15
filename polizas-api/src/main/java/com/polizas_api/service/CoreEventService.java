package com.polizas_api.service;


import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class CoreEventService {

    public void enviarEvento(String evento, Long polizaId) {

        Map<String,Object> body = new HashMap<>();
        body.put("evento", evento);
        body.put("polizaId", polizaId);

        System.out.println("Enviando evento al CORE -> " + body);
    }
}