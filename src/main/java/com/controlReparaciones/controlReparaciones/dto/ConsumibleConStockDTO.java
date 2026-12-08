package com.controlReparaciones.controlReparaciones.dto;

public class ConsumibleConStockDTO {

    private Integer idConsumible;
    private String consumibleCodigo;
    private String consumibleDescripcion;
    private String consumibleUnidad;
    private Integer stock;

    public ConsumibleConStockDTO() {
    }

    public ConsumibleConStockDTO(Integer idConsumible, String consumibleCodigo, String consumibleDescripcion, String consumibleUnidad, Integer stock) {
        this.idConsumible = idConsumible;
        this.consumibleCodigo = consumibleCodigo;
        this.consumibleDescripcion = consumibleDescripcion;
        this.consumibleUnidad = consumibleUnidad;
        this.stock = stock;
    }

    public Integer getIdConsumible() {
        return idConsumible;
    }

    public void setIdConsumible(Integer idConsumible) {
        this.idConsumible = idConsumible;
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

    public String getConsumibleUnidad() {
        return consumibleUnidad;
    }

    public void setConsumibleUnidad(String consumibleUnidad) {
        this.consumibleUnidad = consumibleUnidad;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}