package com.polizas_api.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.polizas_api.model.Riesgo;
import com.polizas_api.service.PolizaService;

@RestController
@RequestMapping("/riesgos")
public class RiesgoController {

    private final PolizaService polizaService;

    public RiesgoController(PolizaService polizaService) {
        this.polizaService = polizaService;
    }

    @PostMapping("/{id}/cancelar")
    public Riesgo cancelar(@PathVariable Long id){
        return polizaService.cancelarRiesgo(id);
    }

}
