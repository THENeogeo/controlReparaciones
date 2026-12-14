package com.controlReparaciones.controlReparaciones.dto;

import java.time.LocalDate;

public class RegistroConsumibleDTO {

    private Integer idRegistroConsumible;
    private Integer idSolicitud;
    private Integer idTipoConsumible;
    private String tipoConsumible;
    private Integer idConsumible;
    private String consumible;
    private String consumibleUnidad;
    private String unidad;
    private Integer unidadesSolicitadas;
    private String codigo;
    private String numeroVale;
    private String descripcionRegistro;
    private String area;
    private String numeroArea;
    private LocalDate fechaRegistro;
    private LocalDate fechaEntrega;
    private Integer idEstadoSolicitud;
    private String estadoSolicitud;

    public RegistroConsumibleDTO() {
    }

    public RegistroConsumibleDTO(Integer idRegistroConsumible, Integer idTipoConsumible, String tipoConsumible, Integer idConsumible, String consumible, String consumibleUnidad, String unidad, Integer unidadesSolicitadas, String codigo, String numeroVale, String descripcionRegistro, String area, String numeroArea, LocalDate fechaRegistro, LocalDate fechaEntrega, Integer idEstadoSolicitud, String estadoSolicitud) {
        this(idRegistroConsumible, idRegistroConsumible, idTipoConsumible, tipoConsumible, idConsumible, consumible, consumibleUnidad, unidad, unidadesSolicitadas, codigo, numeroVale, descripcionRegistro, area, numeroArea, fechaRegistro, fechaEntrega, idEstadoSolicitud, estadoSolicitud);
    }

    public RegistroConsumibleDTO(Integer idRegistroConsumible, Integer idSolicitud, Integer idTipoConsumible, String tipoConsumible, Integer idConsumible, String consumible, String consumibleUnidad, String unidad, Integer unidadesSolicitadas, String codigo, String numeroVale, String descripcionRegistro, String area, String numeroArea, LocalDate fechaRegistro, LocalDate fechaEntrega, Integer idEstadoSolicitud, String estadoSolicitud) {
        this.idRegistroConsumible = idRegistroConsumible;
        this.idSolicitud = idSolicitud;
        this.idTipoConsumible = idTipoConsumible;
        this.tipoConsumible = tipoConsumible;
        this.idConsumible = idConsumible;
        this.consumible = consumible;
        this.consumibleUnidad = consumibleUnidad;
        this.unidad = unidad;
        this.unidadesSolicitadas = unidadesSolicitadas;
        this.codigo = codigo;
        this.numeroVale = numeroVale;
        this.descripcionRegistro = descripcionRegistro;
        this.area = area;
        this.numeroArea = numeroArea;
        this.fechaRegistro = fechaRegistro;
        this.fechaEntrega = fechaEntrega;
        this.idEstadoSolicitud = idEstadoSolicitud;
        this.estadoSolicitud = estadoSolicitud;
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

    public String getTipoConsumible() {
        return tipoConsumible;
    }

    public void setTipoConsumible(String tipoConsumible) {
        this.tipoConsumible = tipoConsumible;
    }

    public Integer getIdConsumible() {
        return idConsumible;
    }

    public void setIdConsumible(Integer idConsumible) {
        this.idConsumible = idConsumible;
    }

    public String getConsumible() {
        return consumible;
    }

    public void setConsumible(String consumible) {
        this.consumible = consumible;
    }

    public String getConsumibleUnidad() {
        return consumibleUnidad;
    }

    public void setConsumibleUnidad(String consumibleUnidad) {
        this.consumibleUnidad = consumibleUnidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public Integer getUnidadesSolicitadas() {
        return unidadesSolicitadas;
    }

    public void setUnidadesSolicitadas(Integer unidadesSolicitadas) {
        this.unidadesSolicitadas = unidadesSolicitadas;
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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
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

    public Integer getIdEstadoSolicitud() {
        return idEstadoSolicitud;
    }

    public void setIdEstadoSolicitud(Integer idEstadoSolicitud) {
        this.idEstadoSolicitud = idEstadoSolicitud;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }
}