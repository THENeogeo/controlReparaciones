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
import java.time.OffsetDateTime;

/**
 *
 * @author gramirez25
 */
@Entity
@Table(name = "consumibles_inventario_historial")
public class Consumibles_Inventario_Historial implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inventario_historial")
    private Integer idInventarioHistorial;
    
    // Relación con la tabla consumibles_inventario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consumible_inventario_id")
    private Consumibles_Inventario consumibleInventario;
    
    @Column(name = "fecha")
    private OffsetDateTime fecha;
    
    @Column(name = "tipo_movimiento")
    private String tipoMovimiento;
    
    @Column(name = "cantidad")
    private Integer cantidad;
    
    @Column(name = "stock_anterior")
    private Integer stockAnterior;
    
    @Column(name = "stock_resultante")
    private Integer stockResultante;
    
    @Column(name = "descripcion_movimiento")
    private String descripcionMovimiento;
    
    @Column(name = "usuario_id")
    private Integer usuarioId;

    public Consumibles_Inventario_Historial() {
    }

    public Consumibles_Inventario_Historial(Integer idInventarioHistorial, Consumibles_Inventario consumibleInventario, OffsetDateTime fecha, String tipoMovimiento, Integer cantidad, Integer stockAnterior, Integer stockResultante, String descripcionMovimiento, Integer usuarioId) {
        this.idInventarioHistorial = idInventarioHistorial;
        this.consumibleInventario = consumibleInventario;
        this.fecha = fecha;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.stockAnterior = stockAnterior;
        this.stockResultante = stockResultante;
        this.descripcionMovimiento = descripcionMovimiento;
        this.usuarioId = usuarioId;
    }

    public Integer getIdInventarioHistorial() {
        return idInventarioHistorial;
    }

    public void setIdInventarioHistorial(Integer idInventarioHistorial) {
        this.idInventarioHistorial = idInventarioHistorial;
    }

    public Consumibles_Inventario getConsumibleInventario() {
        return consumibleInventario;
    }

    public void setConsumibleInventario(Consumibles_Inventario consumibleInventario) {
        this.consumibleInventario = consumibleInventario;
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
    
    
    
}
