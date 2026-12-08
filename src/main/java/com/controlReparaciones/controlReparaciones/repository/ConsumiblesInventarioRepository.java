package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author gramirez25
 */
public interface ConsumiblesInventarioRepository extends JpaRepository<Consumibles_Inventario, Integer> {

    Optional<Consumibles_Inventario> findByConsumibleId_IdConsumible(Integer idConsumible);

    @Query("SELECT new com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO(" +
           "ci.idConsumibleInventario, c.idConsumible, c.consumibleCodigo, c.consumibleDescripcion, " +
           "c.consumibleUnidad, COALESCE(ci.stock, 0), ci.fechaRegistro, ci.fechaUltimoMovimiento) " +
           "FROM Cat_Consumibles c " +
           "LEFT JOIN Consumibles_Inventario ci ON ci.consumibleId.idConsumible = c.idConsumible " +
           "WHERE c.estatus = 1 " +
           "ORDER BY c.idConsumible ASC")
    List<InventarioConsumibleDTO> obtenerInventarioDTO();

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