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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

/**
 *
 * @author gramirez25
 */

@Entity
@Table(name = "consumibles_inventario")
public class Consumibles_Inventario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_consumible_inventario")
    private Integer idConsumibleInventario;

    // Relación con la tabla catalogo_consumibles
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consumible_id")
    private Cat_Consumibles consumibleId;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "fecha_registro")
    private OffsetDateTime fechaRegistro;

    @Column(name = "fecha_ultimo_movimiento")
    private OffsetDateTime fechaUltimoMovimiento;

    public Consumibles_Inventario() {
    }

    public Consumibles_Inventario(Integer idConsumibleInventario, Cat_Consumibles consumibleId, Integer stock, OffsetDateTime fechaRegistro, OffsetDateTime fechaUltimoMovimiento) {
        this.idConsumibleInventario = idConsumibleInventario;
        this.consumibleId = consumibleId;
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

    public Cat_Consumibles getConsumibleId() {
        return consumibleId;
    }

    public void setConsumibleId(Cat_Consumibles consumibleId) {
        this.consumibleId = consumibleId;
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
