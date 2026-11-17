/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario_Historial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author gramirez25
 */
public interface ConsumiblesInventarioHistorialRepository extends JpaRepository<Consumibles_Inventario_Historial, Integer> {
    
    @Query(value = """
        SELECT
            h.id_inventario_historial,
            h.consumible_inventario_id,
            cc.id_consumible,
            cc.consumible_codigo,
            cc.consumible_descripcion,
            h.fecha,
            h.tipo_movimiento,
            h.cantidad,
            h.stock_anterior,
            h.stock_resultante,
            h.descripcion_movimiento,
            h.usuario_id,
            u.nombre
        FROM consumibles_inventario_historial h
        INNER JOIN consumibles_inventario ci
            ON ci.id_consumible_inventario = h.consumible_inventario_id
        INNER JOIN catalogo_consumibles cc
            ON cc.id_consumible = ci.consumible_id
        INNER JOIN usuarios u
            ON u.id = h.usuario_id
        WHERE cc.id_consumible = :consumibleId
        ORDER BY h.fecha DESC
        """, nativeQuery = true)
    List<Object[]> obtenerHistorial(@Param("consumibleId") Integer consumibleId
    );
    
}
