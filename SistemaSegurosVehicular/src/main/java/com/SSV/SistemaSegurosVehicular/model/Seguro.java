package com.SSV.SistemaSegurosVehicular.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "seguros")
public class Seguro {

    @Id
    private String idSeguro;

    private String compania;
    private String numeroPoliza;
    private String fechaInicio;
    private String fechaVencimiento;

    @ManyToOne
    @JoinColumn(name = "idVehiculo")
    @JsonIgnoreProperties("seguros")
    private Vehiculo vehiculo;


    public Seguro() {}

    public void setIdSeguro(String idSeguro) {
        this.idSeguro = idSeguro;
    }

    public void setCompania(String compania) {
        this.compania = compania;
    }

    public void setNumeroPoliza(String numeroPoliza) {
        this.numeroPoliza = numeroPoliza;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
}
