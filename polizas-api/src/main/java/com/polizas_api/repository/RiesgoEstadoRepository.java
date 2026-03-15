package com.polizas_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.polizas_api.model.RiesgoEstado;

public interface RiesgoEstadoRepository extends JpaRepository<RiesgoEstado, Long> {

    RiesgoEstado findByNombre(String nombre);

}