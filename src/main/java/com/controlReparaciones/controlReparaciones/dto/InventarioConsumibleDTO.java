/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.dto;

import java.time.OffsetDateTime;

/**
 *
 * @author gramirez25
 */
public class InventarioConsumibleDTO {
    
    private Integer idConsumibleInventario;
    private Integer consumibleId;
    private String consumibleCodigo;
    private String consumibleDescripcion;
    private String consumibleUnidad;
    private Integer stock;
    private OffsetDateTime fechaRegistro;
    private OffsetDateTime fechaUltimoMovimiento;

    public InventarioConsumibleDTO() {
    }

    public InventarioConsumibleDTO(Integer idConsumibleInventario, Integer consumibleId, String consumibleCodigo, String consumibleDescripcion, String consumibleUnidad, Integer stock, OffsetDateTime fechaRegistro, OffsetDateTime fechaUltimoMovimiento) {
        this.idConsumibleInventario = idConsumibleInventario;
        this.consumibleId = consumibleId;
        this.consumibleCodigo = consumibleCodigo;
        this.consumibleDescripcion = consumibleDescripcion;
        this.consumibleUnidad = consumibleUnidad;
        this.stock = stock;
        this.fechaRegistro = fechaRegistro;
        this.fechaUltimoMovimiento = fechaUltimoMovimiento;
    }

    public Integer getIdConsumibleInventario() {
        return idConsumibleInventario;
    }

    public void setIdConsumibleInventario(Integer idConsumibleInventario) {
        this.idConsumibleInventario = idConsumibleInventario;
    }

    public Integer getConsumibleId() {
        return consumibleId;
    }

    public void setConsumibleId(Integer consumibleId) {
        this.consumibleId = consumibleId;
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

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public OffsetDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(OffsetDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public OffsetDateTime getFechaUltimoMovimiento() {
        return fechaUltimoMovimiento;
    }

    public void setFechaUltimoMovimiento(OffsetDateTime fechaUltimoMovimiento) {
        this.fechaUltimoMovimiento = fechaUltimoMovimiento;
    }
    
    
    
}
