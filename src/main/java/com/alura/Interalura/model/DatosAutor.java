package com.alura.Interalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DatosAutor {

    @JsonAlias("name")
    private String nombre;

    @JsonAlias("birth_year")
    private Integer fechaDeNacimiento;

    @JsonAlias("death_year")
    private Integer fechaDeFallecimiento;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // CORRECCIÓN: Ahora devuelve Integer
    public Integer getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    // CORRECCIÓN: Ahora recibe Integer
    public void setFechaDeNacimiento(Integer fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    // CORRECCIÓN: Ahora devuelve Integer
    public Integer getFechaDeFallecimiento() {
        return fechaDeFallecimiento;
    }

    // CORRECCIÓN: Ahora recibe Integer
    public void setFechaDeFallecimiento(Integer fechaDeFallecimiento) {
        this.fechaDeFallecimiento = fechaDeFallecimiento;
    }

    @Override
    public String toString() {
        return "Autor: " + nombre + " (" + fechaDeNacimiento + "-" + fechaDeFallecimiento + ")";
    }
}
