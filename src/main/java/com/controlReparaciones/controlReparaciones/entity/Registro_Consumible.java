package com.controlReparaciones.controlReparaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "registro_consumible")
public class Registro_Consumible implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro_consumible")
    private Integer idRegistroConsumible;

    @Column(name = "id_solicitud", nullable = false)
    private Integer idSolicitud;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo_consumible_id", nullable = false)
    private Cat_Tipo_Consumibles tipoConsumible;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "consumible_id", nullable = false)
    private Cat_Consumibles consumible;

    @Column(name = "unidades_solicitadas", nullable = false)
    private Integer unidadesSolicitadas;

    @Column(name = "unidad")
    private String unidad;

    @Column(name = "codigo", nullable = false)
    private String codigo;

    @Column(name = "numero_vale")
    private String numeroVale;

    @Column(name = "descripcion_registro", nullable = false)
    private String descripcionRegistro;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "area_id", nullable = false)
    private Cat_Areas area;

    @Column(name = "numero_area")
    private String numeroArea;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_solicitud_id", nullable = false)
    private Cat_Estado_Solicitud estadoSolicitud;

    public Registro_Consumible() {
    }

    public Integer getIdRegistroConsumible() {
        return idRegistroConsumible;
    }

    public void setIdRegistroConsumible(Integer idRegistroConsumible) {
        this.idRegistroConsumible = idRegistroConsumible;
    }

    public Integer getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Integer idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Cat_Tipo_Consumibles getTipoConsumible() {
        return tipoConsumible;
    }

    public void setTipoConsumible(Cat_Tipo_Consumibles tipoConsumible) {
        this.tipoConsumible = tipoConsumible;
    }

    public Cat_Consumibles getConsumible() {
        return consumible;
    }

    public void setConsumible(Cat_Consumibles consumible) {
        this.consumible = consumible;
    }

    public Integer getUnidadesSolicitadas() {
        return unidadesSolicitadas;
    }

    public void setUnidadesSolicitadas(Integer unidadesSolicitadas) {
        this.unidadesSolicitadas = unidadesSolicitadas;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNumeroVale() {
        return numeroVale;
    }

    public void setNumeroVale(String numeroVale) {
        this.numeroVale = numeroVale;
    }

    public String getDescripcionRegistro() {
        return descripcionRegistro;
    }

    public void setDescripcionRegistro(String descripcionRegistro) {
        this.descripcionRegistro = descripcionRegistro;
    }

    public Cat_Areas getArea() {
        return area;
    }

    public void setArea(Cat_Areas area) {
        this.area = area;
    }

    public String getNumeroArea() {
        return numeroArea;
    }

    public void setNumeroArea(String numeroArea) {
        this.numeroArea = numeroArea;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Cat_Estado_Solicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(Cat_Estado_Solicitud estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    @PrePersist
    protected void onCreate() {
        if (this.fechaRegistro == null) {
            this.fechaRegistro = LocalDate.now();
        }
        if (this.unidadesSolicitadas == null) {
            this.unidadesSolicitadas = 1;
        }
        if (this.estadoSolicitud == null) {
            this.estadoSolicitud = new Cat_Estado_Solicitud(2, "Pendiente");
        }
    }
}