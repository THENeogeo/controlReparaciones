package com.controlReparaciones.controlReparaciones.service;

import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleEditarDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroReparacionDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroReparacionEditarDTO;
import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import com.controlReparaciones.controlReparaciones.entity.Registro_Reparacion;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 *
 * @author gramirez25
 */
public interface RegistroReparacionService {

    public List<Registro_Reparacion> findAllRegistroReparacion();

    public List<RegistroReparacionDTO> findAllRegistroReparacionDTO();

    public RegistroReparacionDTO findOneRegistroReparacion(Integer idRegistroReparacion);

    public Registro_Reparacion saveRegistroReparacion(Registro_Reparacion registroReparacion);

    public Registro_Reparacion updateRegistroReparacion(Integer idRegistroReparacion, Registro_Reparacion registroReparacion);

    public void modificarRegistroReparacion(Integer idRegistroReparacion, RegistroReparacionEditarDTO dto);

    public RegistroReparacionEditarDTO findOneRegistroReparacionEditar(Integer idRegistroReparacion);

    public List<RegistroReparacionDTO> findAllReparacionesByDateDTO(LocalDate fechaInicio, LocalDate fechaFin);

    public void eliminarRegistroReparacion(Integer idReparacion);

    public Map<String, Object> obtenerSolicitudesDisponiblesPorArea(Integer idArea, Integer anio);

    public Registro_Consumible saveRegistroConsumible(Registro_Consumible registroConsumible);

    public List<Registro_Consumible> saveRegistrosConsumibleMultiples(List<Registro_Consumible> registros);

    public List<RegistroConsumibleDTO> findAllRegistroConsumibleDTO();

    public List<RegistroConsumibleDTO> findAllConsumiblesByDateDTO(LocalDate fechaInicio, LocalDate fechaFin);

    public RegistroConsumibleEditarDTO findOneRegistroConsumibleEditar(Integer idRegistroConsumible);

    public void modificarRegistroConsumible(Integer idRegistroConsumible, RegistroConsumibleEditarDTO dto);

    public void eliminarRegistroConsumible(Integer idRegistroConsumible);
}