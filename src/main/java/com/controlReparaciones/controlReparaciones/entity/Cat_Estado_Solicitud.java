package com.controlReparaciones.controlReparaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "catalogo_estado_solicitud")
public class Cat_Estado_Solicitud implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado_solicitud")
    private Integer idEstadoSolicitud;

    @Column(name = "descripcion_estado_solicitud", nullable = false)
    private String descripcionEstadoSolicitud;

    public Cat_Estado_Solicitud() {
    }

    public Cat_Estado_Solicitud(Integer idEstadoSolicitud, String descripcionEstadoSolicitud) {
        this.idEstadoSolicitud = idEstadoSolicitud;
        this.descripcionEstadoSolicitud = descripcionEstadoSolicitud;
    }

    public Integer getIdEstadoSolicitud() {
        return idEstadoSolicitud;
    }

    public void setIdEstadoSolicitud(Integer idEstadoSolicitud) {
        this.idEstadoSolicitud = idEstadoSolicitud;
    }

    public String getDescripcionEstadoSolicitud() {
        return descripcionEstadoSolicitud;
    }

    public void setDescripcionEstadoSolicitud(String descripcionEstadoSolicitud) {
        this.descripcionEstadoSolicitud = descripcionEstadoSolicitud;
    }
}