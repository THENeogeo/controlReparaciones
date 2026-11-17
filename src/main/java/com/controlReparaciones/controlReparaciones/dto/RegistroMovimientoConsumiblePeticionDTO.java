/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.dto;

/**
 *
 * @author gramirez25
 */
public class RegistroMovimientoConsumiblePeticionDTO {
    
    private Integer consumibleId;
    private String tipoMovimiento;
    private Integer cantidad;
    private String descripcionMovimiento;
    private Integer usuarioId;

    public RegistroMovimientoConsumiblePeticionDTO() {
    }

    public RegistroMovimientoConsumiblePeticionDTO(Integer consumibleId, String tipoMovimiento, Integer cantidad, String descripcionMovimiento, Integer usuarioId) {
        this.consumibleId = consumibleId;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.descripcionMovimiento = descripcionMovimiento;
        this.usuarioId = usuarioId;
    }

    public Integer getConsumibleId() {
        return consumibleId;
    }

    public void setConsumibleId(Integer consumibleId) {
        this.consumibleId = consumibleId;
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

    
}
