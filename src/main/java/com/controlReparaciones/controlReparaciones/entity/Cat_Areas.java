package com.controlReparaciones.controlReparaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author Geovani
 */
@Entity
@Table(name = "catalogo_areas")
public class Cat_Areas implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_area")
    private Integer idArea;

    @Column(name = "area_descripcion", nullable = false)
    private String descripcion;

    @Column(name = "area_numero")
    private String areaNumero;

    private Integer estatus = 1;

    public Cat_Areas() {
    }

    public Cat_Areas(Integer idArea, String descripcion) {
        this.idArea = idArea;
        this.descripcion = descripcion;
    }

    public Cat_Areas(Integer idArea, String descripcion, String areaNumero) {
        this.idArea = idArea;
        this.descripcion = descripcion;
        this.areaNumero = areaNumero;
    }

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAreaNumero() {
        return areaNumero;
    }

    public void setAreaNumero(String areaNumero) {
        this.areaNumero = areaNumero;
    }

    public Integer getEstatus() {
        return estatus;
    }

    public void setEstatus(Integer estatus) {
        this.estatus = estatus;
    }
}