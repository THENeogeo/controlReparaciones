/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
 * @author gramirez25
 */
@Entity
@Table(name = "catalogo_tipo_consumibles")
public class Cat_Tipo_Consumibles implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_consumible")
    private Integer idTipoConsumible;
    
    @Column(name = "tipo_consumible_descripcion", nullable = false)
    private String tipoConsumibleDescripcion;
    
    @Column(name = "estatus")
    private Integer estatus = 1;

    public Cat_Tipo_Consumibles() {
    }

    public Cat_Tipo_Consumibles(Integer idTipoConsumible, String tipoConsumibleDescripcion) {
        this.idTipoConsumible = idTipoConsumible;
        this.tipoConsumibleDescripcion = tipoConsumibleDescripcion;
    }

    public Integer getIdTipoConsumible() {
        return idTipoConsumible;
    }

    public void setIdTipoConsumible(Integer idTipoConsumible) {
        this.idTipoConsumible = idTipoConsumible;
    }

    public String getTipoConsumibleDescripcion() {
        return tipoConsumibleDescripcion;
    }

    public void setTipoConsumibleDescripcion(String tipoConsumibleDescripcion) {
        this.tipoConsumibleDescripcion = tipoConsumibleDescripcion;
    }

    public Integer getEstatus() {
        return estatus;
    }

    public void setEstatus(Integer estatus) {
        this.estatus = estatus;
    }
    
    
    
}
