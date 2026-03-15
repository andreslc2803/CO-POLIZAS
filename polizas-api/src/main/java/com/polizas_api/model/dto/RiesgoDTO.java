package com.polizas_api.model.dto;

import lombok.Data;

@Data
public class RiesgoDTO {

    private Long id;
    private String estado;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
}