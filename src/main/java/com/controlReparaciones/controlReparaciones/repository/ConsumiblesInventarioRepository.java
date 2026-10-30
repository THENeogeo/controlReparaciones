/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author gramirez25
 */
public interface ConsumiblesInventarioRepository extends JpaRepository<Consumibles_Inventario, Integer>{
    
    // Registrar estrada, salida o ajuste de inventario
    @Transactional
    @Query(value = """
        SELECT
            id_inventario_historial,
            consumible_inventario_id,
            stock_anterior,
            stock_resultante,
            fecha
        FROM public.fn_registrar_movimiento_consumible(
            :consumibleId,
            :tipoMovimiento,
            :cantidad,
            :descripcionMovimiento,
            :usuarioId
        )
        """, nativeQuery = true)
    List<Object[]> registrarMovimientoConsumible(@Param("consumibleId") Integer consumibleId,
            @Param("tipoMovimiento") String tipoMovimiento,
            @Param("cantidad") Integer cantidad,
            @Param("descripcionMovimiento") String descripcionMovimiento,
            @Param("usuarioId") Integer usuarioId);
    
}
