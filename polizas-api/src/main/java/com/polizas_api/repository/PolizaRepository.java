package com.polizas_api.repository;

import com.polizas_api.model.Poliza;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {

    List<Poliza> findByTipo_NombreAndEstado_Nombre(String tipo, String estado);

}