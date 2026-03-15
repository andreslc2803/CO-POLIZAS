package com.polizas_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.polizas_api.model.Poliza;
import com.polizas_api.model.Riesgo;
import com.polizas_api.model.RiesgoEstado;
import com.polizas_api.model.dto.PolizaDTO;
import com.polizas_api.model.dto.RiesgoDTO;
import com.polizas_api.repository.PolizaRepository;
import com.polizas_api.repository.RiesgoEstadoRepository;
import com.polizas_api.repository.RiesgoRepository;

import lombok.Data;

@Service
public class PolizaService {
	
	private PolizaRepository polizaRepository;
	private RiesgoRepository riesgoRepository;
	private RiesgoEstadoRepository riesgoEstadoRepository;
	private CoreEventService coreEventService;

	public PolizaService(
	        PolizaRepository polizaRepository,
	        RiesgoRepository riesgoRepository,
	        RiesgoEstadoRepository riesgoEstadoRepository,
	        CoreEventService coreEventService) {

	    this.polizaRepository = polizaRepository;
	    this.riesgoRepository = riesgoRepository;
	    this.riesgoEstadoRepository = riesgoEstadoRepository;
	    this.coreEventService = coreEventService;
	}

    /**
     * 1. Listar pólizas por tipo y estado
     */
    public List<PolizaDTO> listarPolizas(String tipo, String estado) {

        List<Poliza> polizas = polizaRepository.findByTipo_NombreAndEstado_Nombre(tipo, estado);

        return polizas.stream().map(p -> {
            PolizaDTO dto = new PolizaDTO();
            dto.setId(p.getId());
            dto.setTipo(p.getTipo().getNombre());
            dto.setEstado(p.getEstado().getNombre());
            dto.setCanonMensual(p.getCanonMensual());
            dto.setPrima(p.getPrima());
            dto.setVigenciaMeses(p.getVigenciaMeses());
            return dto;
        }).collect(Collectors.toList());
    }

    /**
     * 2. Obtener riesgos de una póliza
     */
    public List<RiesgoDTO> obtenerRiesgos(Long polizaId) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(poliza.getId());

        return riesgos.stream().map(r -> {
            RiesgoDTO dto = new RiesgoDTO();
            dto.setId(r.getId());
            dto.setEstado(r.getEstado().getNombre());
            return dto;
        }).collect(Collectors.toList());
    }

    /**
     * 3. Renovar póliza
     */
    @Transactional
    public Poliza renovarPoliza(Long polizaId, double ipc) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        if ("CANCELADA".equals(poliza.getEstado().getNombre())) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }

        double nuevoCanon = poliza.getCanonMensual() * (1 + ipc);
        double nuevaPrima = nuevoCanon * poliza.getVigenciaMeses();

        poliza.setCanonMensual(nuevoCanon);
        poliza.setPrima(nuevaPrima);

        poliza.getEstado().setNombre("RENOVADA");

        coreEventService.enviarEvento("ACTUALIZACION", poliza.getId());

        return polizaRepository.save(poliza);
    }

    /**
     * 4. Cancelar póliza
     */
    @Transactional
    public Poliza cancelarPoliza(Long polizaId) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        poliza.getEstado().setNombre("CANCELADA");

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(polizaId);

        for (Riesgo riesgo : riesgos) {
            riesgo.getEstado().setNombre("CANCELADO");
        }

        riesgoRepository.saveAll(riesgos);

        coreEventService.enviarEvento("CANCELACION", poliza.getId());

        return polizaRepository.save(poliza);
    }

    /**
     * 5. Agregar riesgo
     */
    @Transactional
    public Riesgo agregarRiesgo(Long polizaId) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        String tipo = poliza.getTipo().getNombre();

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(polizaId);

        if ("INDIVIDUAL".equals(tipo) && !riesgos.isEmpty()) {
            throw new RuntimeException("Una póliza individual solo puede tener un riesgo");
        }

        Riesgo riesgo = new Riesgo();
        riesgo.setPoliza(poliza);

        RiesgoEstado estado = riesgoEstadoRepository.findById(2L)
                .orElseThrow(() -> new RuntimeException("Estado ACTIVO no encontrado"));
        System.out.println("Estado asignado: " + estado.getNombre());

        riesgo.setEstado(estado);

        return riesgoRepository.save(riesgo);
    }

    /**
     * 6. Cancelar riesgo
     */
    public Riesgo cancelarRiesgo(Long riesgoId) {

        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));

        riesgo.getEstado().setNombre("CANCELADO");

        coreEventService.enviarEvento("ACTUALIZACION", riesgo.getPoliza().getId());
        
        return riesgoRepository.save(riesgo);
    }
}
