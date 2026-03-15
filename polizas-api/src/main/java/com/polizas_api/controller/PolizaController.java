package com.polizas_api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.polizas_api.model.Poliza;
import com.polizas_api.model.Riesgo;
import com.polizas_api.model.dto.PolizaDTO;
import com.polizas_api.model.dto.RiesgoDTO;
import com.polizas_api.service.PolizaService;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    private final PolizaService polizaService;

    public PolizaController(PolizaService polizaService) {
        this.polizaService = polizaService;
    }

    @GetMapping
    public List<PolizaDTO> listar(
            @RequestParam String tipo,
            @RequestParam String estado){

        return polizaService.listarPolizas(tipo, estado);
    }

    @GetMapping("/{id}/riesgos")
    public List<RiesgoDTO> obtenerRiesgos(@PathVariable Long id){
        return polizaService.obtenerRiesgos(id);
    }

    @PostMapping("/{id}/renovar")
    public Poliza renovar(@PathVariable Long id){
        return polizaService.renovarPoliza(id,0.03);
    }

    @PostMapping("/{id}/cancelar")
    public Poliza cancelar(@PathVariable Long id){
        return polizaService.cancelarPoliza(id);
    }

    @PostMapping("/{id}/riesgos")
    public Riesgo agregarRiesgo(@PathVariable Long id){
        return polizaService.agregarRiesgo(id);
    }
}

