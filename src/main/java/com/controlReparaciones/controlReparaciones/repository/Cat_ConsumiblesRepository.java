package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.dto.ConsumibleConStockDTO;
import com.controlReparaciones.controlReparaciones.entity.Cat_Consumibles;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface Cat_ConsumiblesRepository extends JpaRepository<Cat_Consumibles, Integer> {

    @EntityGraph(attributePaths = {"tipoConsumibleId"})
    List<Cat_Consumibles> findAllByOrderByIdConsumibleAsc();

    @EntityGraph(attributePaths = {"tipoConsumibleId"})
    List<Cat_Consumibles> findByTipoConsumibleId_IdTipoConsumibleAndEstatusOrderByIdConsumibleAsc(
            Integer idTipoConsumible, Integer estatus);

    @Query("SELECT new com.controlReparaciones.controlReparaciones.dto.ConsumibleConStockDTO(" +
           "c.idConsumible, c.consumibleCodigo, c.consumibleDescripcion, c.consumibleUnidad, COALESCE(ci.stock, 0)) " +
           "FROM Cat_Consumibles c " +
           "LEFT JOIN Consumibles_Inventario ci ON ci.consumibleId.idConsumible = c.idConsumible " +
           "WHERE c.tipoConsumibleId.idTipoConsumible = :idTipoConsumible AND c.estatus = 1 " +
           "ORDER BY c.idConsumible ASC")
    List<ConsumibleConStockDTO> findConsumiblesConStockByTipo(@Param("idTipoConsumible") Integer idTipoConsumible);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Cat_Consumibles c
        SET c.estatus = CASE
            WHEN c.estatus = 1 THEN 0
            ELSE 1
        END
        WHERE c.idConsumible = :idConsumible""")
    Integer updateEstatusConsumible(@Param("idConsumible") Integer idConsumible);
}