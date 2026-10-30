/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.dto;

/**
 *
 * @author gramirez25
 */
public class RegistroMovimientoConsumibleDTO {
    
    private Integer consumibleID;
    private String tipoMovimiento;
    private Integer cantidad;
    private String descripcionMovimiento;

    public RegistroMovimientoConsumibleDTO() {
    }

    public RegistroMovimientoConsumibleDTO(Integer consumibleID, String tipoMovimiento, Integer cantidad, String descripcionMovimiento) {
        this.consumibleID = consumibleID;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.descripcionMovimiento = descripcionMovimiento;
    }

    public Integer getConsumibleID() {
        return consumibleID;
    }

    public void setConsumibleID(Integer consumibleID) {
        this.consumibleID = consumibleID;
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
    
    
    
}
