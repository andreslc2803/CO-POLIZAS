package com.polizas_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.polizas_api.model.Renovacion;

public interface RenovacionRepository extends JpaRepository<Renovacion, Long> {
}
