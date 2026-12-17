package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleEditarDTO;
import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface Registro_ConsumibleRepository extends JpaRepository<Registro_Consumible, Integer> {

    @Query(value = "SELECT nextval('public.seq_solicitud_consumible')", nativeQuery = true)
    Integer obtenerSiguienteIdSolicitud();

    List<Registro_Consumible> findByIdSolicitud(Integer idSolicitud);

    @Query("SELECT COUNT(DISTINCT r.idSolicitud) FROM Registro_Consumible r " +
           "WHERE r.area.idArea = :idArea " +
           "AND r.fechaRegistro BETWEEN :inicioAnio AND :finAnio")
    long countSolicitudesDistintasByAreaAndRangoFechas(
            @Param("idArea") Integer idArea,
            @Param("inicioAnio") LocalDate inicioAnio,
            @Param("finAnio") LocalDate finAnio);

    @Query("SELECT new com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleDTO(" +
           "r.idRegistroConsumible, r.idSolicitud, tc.idTipoConsumible, tc.tipoConsumibleDescripcion, " +
           "c.idConsumible, c.consumibleDescripcion, c.consumibleUnidad, r.unidad, r.unidadesSolicitadas, " +
           "r.codigo, r.numeroVale, r.descripcionRegistro, a.descripcion, r.numeroArea, r.fechaRegistro, r.fechaEntrega, " +
           "es.idEstadoSolicitud, es.descripcionEstadoSolicitud) " +
           "FROM Registro_Consumible r " +
           "JOIN r.tipoConsumible tc " +
           "JOIN r.consumible c " +
           "JOIN r.area a " +
           "JOIN r.estadoSolicitud es " +
           "ORDER BY r.idSolicitud ASC, r.idRegistroConsumible ASC")
    List<RegistroConsumibleDTO> findAllConsumiblesDTO();

    @Query("SELECT new com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleDTO(" +
           "r.idRegistroConsumible, r.idSolicitud, tc.idTipoConsumible, tc.tipoConsumibleDescripcion, " +
           "c.idConsumible, c.consumibleDescripcion, c.consumibleUnidad, r.unidad, r.unidadesSolicitadas, " +
           "r.codigo, r.numeroVale, r.descripcionRegistro, a.descripcion, r.numeroArea, r.fechaRegistro, r.fechaEntrega, " +
           "es.idEstadoSolicitud, es.descripcionEstadoSolicitud) " +
           "FROM Registro_Consumible r " +
           "JOIN r.tipoConsumible tc " +
           "JOIN r.consumible c " +
           "JOIN r.area a " +
           "JOIN r.estadoSolicitud es " +
           "WHERE r.fechaRegistro BETWEEN :fechaInicio AND :fechaFin " +
           "ORDER BY r.idSolicitud ASC, r.idRegistroConsumible ASC")
    List<RegistroConsumibleDTO> findAllConsumiblesByDateDTO(@Param("fechaInicio") LocalDate fechaInicio, @Param("fechaFin") LocalDate fechaFinal);

    @Query("SELECT new com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleEditarDTO(" +
           "r.idRegistroConsumible, r.idSolicitud, tc.idTipoConsumible, c.idConsumible, r.unidadesSolicitadas, " +
           "r.unidad, r.codigo, r.numeroVale, r.descripcionRegistro, a.idArea, r.numeroArea, r.fechaRegistro, r.fechaEntrega, " +
           "es.idEstadoSolicitud) " +
           "FROM Registro_Consumible r " +
           "JOIN r.tipoConsumible tc " +
           "JOIN r.consumible c " +
           "JOIN r.area a " +
           "JOIN r.estadoSolicitud es " +
           "WHERE r.idRegistroConsumible = :idRegistroConsumible")
    RegistroConsumibleEditarDTO findOneRegistroConsumibleEditar(@Param("idRegistroConsumible") Integer idRegistroConsumible);
}