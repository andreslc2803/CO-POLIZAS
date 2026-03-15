package com.polizas_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "RENOVACION")
@Data
public class Renovacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "poliza_id")
    private Poliza poliza;

    private Double ipc;

    private LocalDateTime fechaRenovacion;

}