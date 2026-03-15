package com.polizas_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.polizas_api.repository.PolizaRepository;
import com.polizas_api.repository.RiesgoRepository;
import com.polizas_api.model.Poliza;
import com.polizas_api.model.Riesgo;

@Service
public class PolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;

    public PolizaService(PolizaRepository polizaRepository,
                         RiesgoRepository riesgoRepository) {

        this.polizaRepository = polizaRepository;
        this.riesgoRepository = riesgoRepository;
    }

    /**
     * Listar pólizas por tipo y estado
     */
    public List<Poliza> listarPolizas(String tipo, String estado) {
        return polizaRepository.findByTipo_NombreAndEstado_Nombre(tipo, estado);
    }

    /**
     * Obtener riesgos de una póliza
     */
    public List<Riesgo> obtenerRiesgos(Long polizaId) {
        return riesgoRepository.findByPolizaId(polizaId);
    }

    /**
     * Renovar póliza aplicando IPC
     */
    public Poliza renovarPoliza(Long id, double ipc) {

        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        // regla: no renovar póliza cancelada
        if ("CANCELADA".equals(poliza.getEstado().getNombre())) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }

        // incremento IPC
        double nuevoCanon = poliza.getCanonMensual() * (1 + ipc);
        double nuevaPrima = nuevoCanon * poliza.getVigenciaMeses();

        poliza.setCanonMensual(nuevoCanon);
        poliza.setPrima(nuevaPrima);

        poliza.getEstado().setNombre("RENOVADA");

        return polizaRepository.save(poliza);
    }

    /**
     * Cancelar póliza y todos sus riesgos
     */
    public Poliza cancelarPoliza(Long id) {

        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        poliza.getEstado().setNombre("CANCELADA");

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(id);

        for (Riesgo riesgo : riesgos) {
            riesgo.getEstado().setNombre("CANCELADO");
        }

        riesgoRepository.saveAll(riesgos);

        return polizaRepository.save(poliza);
    }

    /**
     * Agregar riesgo a póliza
     */
    public Riesgo agregarRiesgo(Long polizaId) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        String tipo = poliza.getTipo().getNombre();

        List<Riesgo> riesgos = riesgoRepository.findByPolizaId(polizaId);

        if ("INDIVIDUAL".equals(tipo) && !riesgos.isEmpty()) {
            throw new RuntimeException("Una póliza individual solo puede tener un riesgo");
        }

        if (!"INDIVIDUAL".equals(tipo) && !"COLECTIVA".equals(tipo)) {
            throw new RuntimeException("Tipo de póliza no válido");
        }
        
        if ("CANCELADA".equals(poliza.getEstado().getNombre())) {
            throw new RuntimeException("La póliza está cancelada");
        }

        Riesgo riesgo = new Riesgo();
        riesgo.setPoliza(poliza);

        return riesgoRepository.save(riesgo);
    }

    /**
     * Cancelar riesgo
     */
    public Riesgo cancelarRiesgo(Long riesgoId) {

    	Riesgo riesgo = riesgoRepository.findById(riesgoId)
    	        .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));

    	if ("CANCELADA".equals(riesgo.getPoliza().getEstado().getNombre())) {
    	    throw new RuntimeException("No se puede modificar riesgos de una póliza cancelada");
    	}

    	riesgo.getEstado().setNombre("CANCELADO");

    	return riesgoRepository.save(riesgo);

    }
}
