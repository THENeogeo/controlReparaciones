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
public class HistorialConsumibleDTO {
    
    private Integer idInventarioHistorial;
    private Integer consumibleInventarioId;
    private Integer consumibleId;

    private String consumibleCodigo;
    private String consumibleDescripcion;

    private OffsetDateTime fecha;

    private String tipoMovimiento;

    private Integer cantidad;
    private Integer stockAnterior;
    private Integer stockResultante;

    private String descripcionMovimiento;

    private Integer usuarioId;
    private String usuarioResponsable;

    public HistorialConsumibleDTO() {
    }

    public HistorialConsumibleDTO(Integer idInventarioHistorial, Integer consumibleInventarioId, Integer consumibleId, String consumibleCodigo, String consumibleDescripcion, OffsetDateTime fecha, String tipoMovimiento, Integer cantidad, Integer stockAnterior, Integer stockResultante, String descripcionMovimiento, Integer usuarioId, String usuarioResponsable) {
        this.idInventarioHistorial = idInventarioHistorial;
        this.consumibleInventarioId = consumibleInventarioId;
        this.consumibleId = consumibleId;
        this.consumibleCodigo = consumibleCodigo;
        this.consumibleDescripcion = consumibleDescripcion;
        this.fecha = fecha;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.stockAnterior = stockAnterior;
        this.stockResultante = stockResultante;
        this.descripcionMovimiento = descripcionMovimiento;
        this.usuarioId = usuarioId;
        this.usuarioResponsable = usuarioResponsable;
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

    public OffsetDateTime getFecha() {
        return fecha;
    }

    public void setFecha(OffsetDateTime fecha) {
        this.fecha = fecha;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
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

    public String getDescripcionMovimiento() {
        return descripcionMovimiento;
    }

    public void setDescripcionMovimiento(String descripcionMovimiento) {
        this.descripcionMovimiento = descripcionMovimiento;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUsuarioResponsable() {
        return usuarioResponsable;
    }

    public void setUsuarioResponsable(String usuarioResponsable) {
        this.usuarioResponsable = usuarioResponsable;
    }

    
    
}
