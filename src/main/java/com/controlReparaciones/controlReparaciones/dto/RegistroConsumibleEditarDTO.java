package com.controlReparaciones.controlReparaciones.dto;

import java.time.LocalDate;

public class RegistroConsumibleEditarDTO {

    private Integer idRegistroConsumible;
    private Integer idSolicitud;
    private Integer idTipoConsumible;
    private Integer idConsumible;
    private Integer unidadesSolicitadas;
    private String unidad;
    private String codigo;
    private String numeroVale;
    private String descripcionRegistro;
    private Integer idArea;
    private String numeroArea;
    private LocalDate fechaRegistro;
    private LocalDate fechaEntrega;
    private Integer idEstadoSolicitud;

    public RegistroConsumibleEditarDTO() {
    }

    public RegistroConsumibleEditarDTO(Integer idRegistroConsumible, Integer idTipoConsumible, Integer idConsumible, Integer unidadesSolicitadas, String unidad, String codigo, String numeroVale, String descripcionRegistro, Integer idArea, String numeroArea, LocalDate fechaRegistro, LocalDate fechaEntrega, Integer idEstadoSolicitud) {
        this(idRegistroConsumible, idRegistroConsumible, idTipoConsumible, idConsumible, unidadesSolicitadas, unidad, codigo, numeroVale, descripcionRegistro, idArea, numeroArea, fechaRegistro, fechaEntrega, idEstadoSolicitud);
    }

    public RegistroConsumibleEditarDTO(Integer idRegistroConsumible, Integer idSolicitud, Integer idTipoConsumible, Integer idConsumible, Integer unidadesSolicitadas, String unidad, String codigo, String numeroVale, String descripcionRegistro, Integer idArea, String numeroArea, LocalDate fechaRegistro, LocalDate fechaEntrega, Integer idEstadoSolicitud) {
        this.idRegistroConsumible = idRegistroConsumible;
        this.idSolicitud = idSolicitud;
        this.idTipoConsumible = idTipoConsumible;
        this.idConsumible = idConsumible;
        this.unidadesSolicitadas = unidadesSolicitadas;
        this.unidad = unidad;
        this.codigo = codigo;
        this.numeroVale = numeroVale;
        this.descripcionRegistro = descripcionRegistro;
        this.idArea = idArea;
        this.numeroArea = numeroArea;
        this.fechaRegistro = fechaRegistro;
        this.fechaEntrega = fechaEntrega;
        this.idEstadoSolicitud = idEstadoSolicitud;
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

    public Integer getIdTipoConsumible() {
        return idTipoConsumible;
    }

    public void setIdTipoConsumible(Integer idTipoConsumible) {
        this.idTipoConsumible = idTipoConsumible;
    }

    public Integer getIdConsumible() {
        return idConsumible;
    }

    public void setIdConsumible(Integer idConsumible) {
        this.idConsumible = idConsumible;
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

    public Integer getIdArea() {
        return idArea;
    }

    public void setIdArea(Integer idArea) {
        this.idArea = idArea;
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

    public Integer getIdEstadoSolicitud() {
        return idEstadoSolicitud;
    }

    public void setIdEstadoSolicitud(Integer idEstadoSolicitud) {
        this.idEstadoSolicitud = idEstadoSolicitud;
    }
}