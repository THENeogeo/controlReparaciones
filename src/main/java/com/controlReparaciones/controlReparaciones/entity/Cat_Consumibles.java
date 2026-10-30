/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author gramirez25
 */
@Entity
@Table(name = "catalogo_consumibles")
public class Cat_Consumibles implements Serializable{
    
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    @Column(name = "id_consumible")
    private Integer idConsumible;
    
    // Relación con la tabla catalogo_tipo_consumibles
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_consumible_id")
    private Cat_Tipo_Consumibles tipoConsumibleId;
    
    @Column(name = "consumible_codigo")
    private String consumibleCodigo;

    @Column(name = "consumible_descripcion")
    private String consumibleDescripcion;

    @Column(name = "consumible_unidad")
    private String consumibleUnidad;

    @Column(name = "estatus")
    private Integer estatus = 1;

    public Cat_Consumibles() {
    }

    public Cat_Consumibles(Integer idConsumible, Cat_Tipo_Consumibles tipoConsumibleId, String consumibleCodigo, String consumibleDescripcion, String consumibleUnidad) {
        this.idConsumible = idConsumible;
        this.tipoConsumibleId = tipoConsumibleId;
        this.consumibleCodigo = consumibleCodigo;
        this.consumibleDescripcion = consumibleDescripcion;
        this.consumibleUnidad = consumibleUnidad;
    }

    public Integer getIdConsumible() {
        return idConsumible;
    }

    public void setIdConsumible(Integer idConsumible) {
        this.idConsumible = idConsumible;
    }

    public Cat_Tipo_Consumibles getTipoConsumibleId() {
        return tipoConsumibleId;
    }

    public void setTipoConsumibleId(Cat_Tipo_Consumibles tipoConsumibleId) {
        this.tipoConsumibleId = tipoConsumibleId;
    }

    public String getConsumibleCodigo() {
        return consumibleCodigo;
    }

    public void setConsumibleCodigo(String consumibleCodigo) {
        this.consumibleCodigo = consumibleCodigo;
    }

    public String getConsumibleDescripcion() {
        return consumibleDescripcion;
    }

    public void setConsumibleDescripcion(String consumibleDescripcion) {
        this.consumibleDescripcion = consumibleDescripcion;
    }

    public String getConsumibleUnidad() {
        return consumibleUnidad;
    }

    public void setConsumibleUnidad(String consumibleUnidad) {
        this.consumibleUnidad = consumibleUnidad;
    }

    public Integer getEstatus() {
        return estatus;
    }

    public void setEstatus(Integer estatus) {
        this.estatus = estatus;
    }
    
    
    
}
