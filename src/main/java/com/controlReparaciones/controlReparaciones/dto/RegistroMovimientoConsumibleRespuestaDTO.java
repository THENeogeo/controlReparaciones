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
public class RegistroMovimientoConsumibleRespuestaDTO {
    
    private Integer idInventarioHistorial;
    private Integer consumibleInventarioId;
    private Integer stockAnterior;
    private Integer stockResultante;
    private OffsetDateTime fecha;

    public RegistroMovimientoConsumibleRespuestaDTO() {
    }

    public RegistroMovimientoConsumibleRespuestaDTO(Integer idInventarioHistorial, Integer consumibleInventarioId, Integer stockAnterior, Integer stockResultante, OffsetDateTime fecha) {
        this.idInventarioHistorial = idInventarioHistorial;
        this.consumibleInventarioId = consumibleInventarioId;
        this.stockAnterior = stockAnterior;
        this.stockResultante = stockResultante;
        this.fecha = fecha;
    }

    public Integer getIdInventarioHistorial() {
        return idInventarioHistorial;
    }

    public void setIdInventarioHistorial(Integer idInventarioHistorial) {
        this.idInventarioHistorial = idInventarioHistorial;
    }

    public Integer getConsumibleInventarioId() {
        return consumibleInventarioId;
    }

    public void setConsumibleInventarioId(Integer consumibleInventarioId) {
        this.consumibleInventarioId = consumibleInventarioId;
    }

    public Integer getStockAnterior() {
        return stockAnterior;
    }

    public void setStockAnterior(Integer stockAnterior) {
        this.stockAnterior = stockAnterior;
    }

    public Integer getStockResultante() {
        return stockResultante;
    }

    public void setStockResultante(Integer stockResultante) {
        this.stockResultante = stockResultante;
    }

    public OffsetDateTime getFecha() {
        return fecha;
    }

    public void setFecha(OffsetDateTime fecha) {
        this.fecha = fecha;
    }
    
    
    
}
