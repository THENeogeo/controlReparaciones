package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Consumibles;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface Cat_Tipo_ConsumiblesRepository extends JpaRepository<Cat_Tipo_Consumibles, Integer> {

    List<Cat_Tipo_Consumibles> findAllByOrderByIdTipoConsumibleAsc();

    @Modifying
    @Transactional
    @Query("""
        UPDATE Cat_Tipo_Consumibles c
        SET c.estatus = CASE
            WHEN c.estatus = 1 THEN 0
            ELSE 1
        END
        WHERE c.idTipoConsumible = :idTipoConsumible""")
    Integer updateEstatusTipoConsumible(@Param("idTipoConsumible") Integer idTipoConsumible);
}