/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.service;

import com.controlReparaciones.controlReparaciones.dto.HistorialConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroMovimientoConsumiblePeticionDTO;
import java.util.List;

/**
 *
 * @author gramirez25
 */
public interface ConsumiblesInventarioService {
    
    // Registrar entrada, salida o ajuste del inventario
    public RegistroMovimientoConsumiblePeticionDTO registrarMovimientoInventario(RegistroMovimientoConsumiblePeticionDTO movimiento);
    
    // Consultar exixtencias de todos los consumibles
    public List<InventarioConsumibleDTO> obtenerInventario();
    
    // Consultar historial de movimientos de un consumible
    public List<HistorialConsumibleDTO> obtenerHistorial(Integer consumibleId);
    
}
