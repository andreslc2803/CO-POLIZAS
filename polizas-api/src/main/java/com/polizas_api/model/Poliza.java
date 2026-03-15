package com.polizas_api.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "POLIZA")
@Data
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private PolizaTipo tipo;

    @ManyToOne
    @JoinColumn(name = "estado_id")
    private PolizaEstado estado;

    @Column(name = "canon_mensual")
    private Double canonMensual;

    private Double prima;

    @Column(name = "vigencia_meses")
    private Integer vigenciaMeses;

    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Riesgo> riesgos;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public PolizaTipo getTipo() {
		return tipo;
	}

	public void setTipo(PolizaTipo tipo) {
		this.tipo = tipo;
	}

	public PolizaEstado getEstado() {
		return estado;
	}

	public void setEstado(PolizaEstado estado) {
		this.estado = estado;
	}

	public Double getCanonMensual() {
		return canonMensual;
	}

	public void setCanonMensual(Double canonMensual) {
		this.canonMensual = canonMensual;
	}

	public Double getPrima() {
		return prima;
	}

	public void setPrima(Double prima) {
		this.prima = prima;
	}

	public Integer getVigenciaMeses() {
		return vigenciaMeses;
	}

	public void setVigenciaMeses(Integer vigenciaMeses) {
		this.vigenciaMeses = vigenciaMeses;
	}

	public List<Riesgo> getRiesgos() {
		return riesgos;
	}

	public void setRiesgos(List<Riesgo> riesgos) {
		this.riesgos = riesgos;
	}
}

