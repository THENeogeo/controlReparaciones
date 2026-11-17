/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.serviceImpl;

import com.controlReparaciones.controlReparaciones.dto.HistorialConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroMovimientoConsumiblePeticionDTO;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioHistorialRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioRepository;
import com.controlReparaciones.controlReparaciones.service.ConsumiblesInventarioService;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author gramirez25
 */

@Service
public class ConsumiblesInventarioServiceImpl implements ConsumiblesInventarioService {
    
    @Autowired
    ConsumiblesInventarioRepository consumiblesInventarioRepository;
    
    @Autowired
    ConsumiblesInventarioHistorialRepository consumiblesInventarioHistorialRepository;
    
    // =====================================================
    // REGISTRAR MOVIMIENTO
    // =====================================================
    @Override
    public RegistroMovimientoConsumiblePeticionDTO registrarMovimientoInventario(RegistroMovimientoConsumiblePeticionDTO movimiento){
        return null;
    };
    
    // =====================================================
    // OBTENER INVENTARIO
    // =====================================================

    public List<InventarioConsumibleDTO> obtenerInventario(){
        return null;
    };
    
    // =====================================================
    // OBTENER HISTORIAL
    // =====================================================
    public List<HistorialConsumibleDTO> obtenerHistorial(Integer consumibleId){
        return null;
    };
    
    // =====================================================
    // MÉTODOS AUXILIARES
    // =====================================================

    private Integer toInteger(Object valor) {
        if (valor == null) {
            return null;
        }
        return ((Number) valor).intValue();
    }

    private OffsetDateTime toOffsetDateTime(Object valor) {
        if (valor == null) {
            return null;
        }

        if (valor instanceof OffsetDateTime) {
            return (OffsetDateTime) valor;
        }

        if (valor instanceof Timestamp) {
            return ((Timestamp) valor)
                    .toLocalDateTime()
                    .atOffset(ZoneOffset.UTC);
        }

        if (valor instanceof LocalDateTime) {
            return ((LocalDateTime) valor)
                    .atOffset(ZoneOffset.UTC);
        }

        if (valor instanceof Date) {
            return OffsetDateTime.ofInstant(
                    java.time.Instant.ofEpochMilli(((Date) valor).getTime()),
                    ZoneOffset.UTC
            );
        }

        throw new IllegalArgumentException(
                "No se puede convertir el valor a OffsetDateTime: "
                + valor.getClass().getName()
        );
    }
    
}
