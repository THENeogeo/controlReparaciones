package com.controlReparaciones.controlReparaciones.serviceImpl;

import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroConsumibleEditarDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroReparacionDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroReparacionEditarDTO;
import com.controlReparaciones.controlReparaciones.entity.Cat_Areas;
import com.controlReparaciones.controlReparaciones.entity.Cat_Consumibles;
import com.controlReparaciones.controlReparaciones.entity.Cat_Estado_Solicitud;
import com.controlReparaciones.controlReparaciones.entity.Cat_Marcas;
import com.controlReparaciones.controlReparaciones.entity.Cat_Modelos;
import com.controlReparaciones.controlReparaciones.entity.Cat_Refacciones;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Consumibles;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Equipos;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Refaccion;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario_Historial;
import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import com.controlReparaciones.controlReparaciones.entity.Registro_Reparacion;
import com.controlReparaciones.controlReparaciones.entity.Usuario;
import com.controlReparaciones.controlReparaciones.repository.Cat_AreasRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_ConsumiblesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Estado_SolicitudRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_MarcasRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_ModelosRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_RefaccionesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_ConsumiblesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_EquiposRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_RefaccionRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioHistorialRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioRepository;
import com.controlReparaciones.controlReparaciones.repository.Registro_ConsumibleRepository;
import com.controlReparaciones.controlReparaciones.repository.Registro_ReparacionRepository;
import com.controlReparaciones.controlReparaciones.repository.UsuarioRepository;
import com.controlReparaciones.controlReparaciones.service.RegistroReparacionService;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author gramirez25
 */
@Service
public class RegistroReparacionServiceImpl implements RegistroReparacionService {

    private static final int LIMITE_SOLICITUDES_ANUAL = 3;

    @Autowired
    private Registro_ReparacionRepository registro_ReparacionRepository;

    @Autowired
    private Cat_Tipo_EquiposRepository cat_Tipo_EquiposRepository;

    @Autowired
    private Cat_MarcasRepository cat_MarcasRepository;

    @Autowired
    private Cat_ModelosRepository cat_ModelosRepository;

    @Autowired
    private Cat_RefaccionesRepository cat_RefaccionesRepository;

    @Autowired
    private Cat_Tipo_RefaccionRepository cat_Tipo_RefaccionRepository;

    @Autowired
    private Cat_AreasRepository cat_AreasRepository;

    @Autowired
    private Registro_ConsumibleRepository registro_ConsumibleRepository;

    @Autowired
    private Cat_Tipo_ConsumiblesRepository cat_Tipo_ConsumiblesRepository;

    @Autowired
    private Cat_ConsumiblesRepository cat_ConsumiblesRepository;

    @Autowired
    private Cat_Estado_SolicitudRepository cat_Estado_SolicitudRepository;

    @Autowired
    private ConsumiblesInventarioRepository consumiblesInventarioRepository;

    @Autowired
    private ConsumiblesInventarioHistorialRepository consumiblesInventarioHistorialRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Registro_Reparacion> findAllRegistroReparacion() {
        return registro_ReparacionRepository.findAll();
    }

    @Override
    public List<RegistroReparacionDTO> findAllRegistroReparacionDTO() {
        return registro_ReparacionRepository.findAllReparacionesDTO();
    }

    @Override
    public RegistroReparacionDTO findOneRegistroReparacion(Integer idRegistroReparacion) {
        return registro_ReparacionRepository.findOneRegistroReparacion(idRegistroReparacion);
    }

    @Override
    public Registro_Reparacion saveRegistroReparacion(Registro_Reparacion registroReparacion) {
        return registro_ReparacionRepository.save(registroReparacion);
    }

    @Transactional
    @Override
    public Registro_Reparacion updateRegistroReparacion(Integer idRegistroReparacion, Registro_Reparacion registroReparacion) {
        Optional<Registro_Reparacion> registroExistente = registro_ReparacionRepository.findById(idRegistroReparacion);

        if (registroExistente.isPresent()) {
            Registro_Reparacion registroOriginal = registroExistente.get();
            registroReparacion.setFechaRegistro(registroOriginal.getFechaRegistro());
            registroReparacion.setIdReparacion(idRegistroReparacion);
            return registro_ReparacionRepository.save(registroReparacion);
        } else {
            return null;
        }
    }

    @Transactional
    @Override
    public void modificarRegistroReparacion(Integer idRegistroReparacion, RegistroReparacionEditarDTO dto) {
        Registro_Reparacion registro = registro_ReparacionRepository.findById(idRegistroReparacion)
                .orElseThrow(() -> new RuntimeException("No existe la reparación con ID: " + idRegistroReparacion));

        Cat_Tipo_Equipos equipoEntidad = cat_Tipo_EquiposRepository.findById(dto.getIdTipoEquipo())
                .orElseThrow(() -> new RuntimeException("No existe el tipo equipo con ID: " + dto.getIdTipoEquipo()));

        Cat_Marcas marcaEntidad = cat_MarcasRepository.findById(dto.getIdMarca())
                .orElseThrow(() -> new RuntimeException("No existe la marca con ID: " + dto.getIdMarca()));

        Cat_Modelos modeloEntidad = cat_ModelosRepository.findById(dto.getIdModelo())
                .orElseThrow(() -> new RuntimeException("No existe el modelo con ID: " + dto.getIdModelo()));

        String inventario = dto.getInventario();

        Cat_Refacciones refaccionEntidad = cat_RefaccionesRepository.findById(dto.getIdRefaccion())
                .orElseThrow(() -> new RuntimeException("No existe la refacción con ID: " + dto.getIdRefaccion()));

        Cat_Tipo_Refaccion tipoRefaccionEntidad = cat_Tipo_RefaccionRepository.findById(dto.getIdTipoRefaccion())
                .orElseThrow(() -> new RuntimeException("No existe el tipo refacción con ID: " + dto.getIdTipoRefaccion()));

        String inventarioRefaccion = dto.getRefaccionInventario();
        String descripcionReporte = dto.getDescripcionReporte();
        String expediente = dto.getExpediente();

        Cat_Areas areaEntidad = cat_AreasRepository.findById(dto.getIdArea())
                .orElseThrow(() -> new RuntimeException("No existe el área con ID: " + dto.getIdArea()));

        LocalDate fecha = dto.getFechaRegistro();

        registro.setTipoEquipo(equipoEntidad);
        registro.setMarca(marcaEntidad);
        registro.setModelo(modeloEntidad);
        registro.setRefaccion(refaccionEntidad);
        registro.setTipoRefaccion(tipoRefaccionEntidad);
        registro.setArea(areaEntidad);

        registro.setInventario(inventario);
        registro.setRefaccionInventario(inventarioRefaccion);
        registro.setDescripcionReporte(descripcionReporte);
        registro.setExpediente(expediente);
        registro.setFechaRegistro(fecha);

        registro_ReparacionRepository.save(registro);
    }

    @Override
    public RegistroReparacionEditarDTO findOneRegistroReparacionEditar(Integer idRegistroReparacion) {
        return registro_ReparacionRepository.findOneRegistroReparacionEditar(idRegistroReparacion);
    }

    @Override
    public List<RegistroReparacionDTO> findAllReparacionesByDateDTO(LocalDate fechaInicio, LocalDate fechaFin) {
        return registro_ReparacionRepository.findAllReparacionesByDateDTO(fechaInicio, fechaFin);
    }

    @Override
    public void eliminarRegistroReparacion(Integer idReparacion) {
        registro_ReparacionRepository.deleteById(idReparacion);
    }

    // --- LÍMITE ANUAL DE SOLICITUDES DE CONSUMIBLES POR ÁREA ---

    @Override
    public Map<String, Object> obtenerSolicitudesDisponiblesPorArea(Integer idArea, Integer anio) {
        if (idArea == null) {
            throw new IllegalArgumentException("El ID del área es obligatorio.");
        }

        Cat_Areas area = cat_AreasRepository.findById(idArea)
                .orElseThrow(() -> new IllegalArgumentException("No existe el área con ID: " + idArea));

        int anioConsulta = (anio != null) ? anio : LocalDate.now().getYear();
        LocalDate inicioAnio = LocalDate.of(anioConsulta, 1, 1);
        LocalDate finAnio = LocalDate.of(anioConsulta, 12, 31);

        long realizadas = registro_ConsumibleRepository
                .countSolicitudesDistintasByAreaAndRangoFechas(area.getIdArea(), inicioAnio, finAnio);
        int restantes = (int) Math.max(0, LIMITE_SOLICITUDES_ANUAL - realizadas);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("idArea", area.getIdArea());
        respuesta.put("anio", anioConsulta);
        respuesta.put("limiteAnual", LIMITE_SOLICITUDES_ANUAL);
        respuesta.put("solicitudesRealizadas", (int) realizadas);
        respuesta.put("solicitudesRestantes", restantes);
        respuesta.put("esUltimaSolicitud", restantes == 1);
        respuesta.put("limiteAlcanzado", restantes == 0);
        return respuesta;
    }

    private void validarLimiteSolicitudesPorArea(Integer idArea, LocalDate fechaRegistro) {
        if (idArea == null) {
            throw new IllegalArgumentException("Debes seleccionar un área válida para registrar la solicitud.");
        }

        int anioConsulta = (fechaRegistro != null) ? fechaRegistro.getYear() : LocalDate.now().getYear();
        LocalDate inicioAnio = LocalDate.of(anioConsulta, 1, 1);
        LocalDate finAnio = LocalDate.of(anioConsulta, 12, 31);

        long realizadas = registro_ConsumibleRepository
                .countSolicitudesDistintasByAreaAndRangoFechas(idArea, inicioAnio, finAnio);

        if (realizadas >= LIMITE_SOLICITUDES_ANUAL) {
            throw new IllegalArgumentException(
                    "El área seleccionada ya alcanzó el límite de " + LIMITE_SOLICITUDES_ANUAL
                    + " solicitudes permitidas para el año " + anioConsulta + "."
            );
        }
    }

    // --- MÉTODOS PARA REGISTRO DE CONSUMIBLES CON DESCUENTO DE INVENTARIO ---

    private Integer obtenerIdUsuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            Usuario usuario = usuarioRepository.findByUsuarioSession(auth.getName());
            if (usuario != null) {
                return usuario.getId();
            }
        }
        return 1;
    }

    private void registrarHistorialInventario(Consumibles_Inventario inventario, String tipoMovimiento, int cantidad, int stockAnterior, int stockResultante, String descripcion) {
        Consumibles_Inventario_Historial historial = new Consumibles_Inventario_Historial();
        historial.setConsumibleInventario(inventario);
        historial.setFecha(OffsetDateTime.now());
        historial.setTipoMovimiento(tipoMovimiento);
        historial.setCantidad(cantidad);
        historial.setStockAnterior(stockAnterior);
        historial.setStockResultante(stockResultante);
        historial.setDescripcionMovimiento(descripcion);
        historial.setUsuarioId(obtenerIdUsuarioActual());
        consumiblesInventarioHistorialRepository.save(historial);
    }

    private Registro_Consumible guardarItemConsumibleConIdSolicitud(Registro_Consumible registroConsumible, Integer idSolicitudGrupo) {
        Integer idConsumible = registroConsumible.getConsumible().getIdConsumible();
        int solicitadas = (registroConsumible.getUnidadesSolicitadas() != null && registroConsumible.getUnidadesSolicitadas() > 0)
                ? registroConsumible.getUnidadesSolicitadas()
                : 1;

        Consumibles_Inventario inventario = consumiblesInventarioRepository.findByConsumibleId_IdConsumible(idConsumible)
                .orElseThrow(() -> new IllegalArgumentException("El consumible seleccionado no cuenta con registro en inventario."));

        int stockAnterior = inventario.getStock() != null ? inventario.getStock() : 0;

        if (stockAnterior < solicitadas) {
            String nombreCons = inventario.getConsumibleId() != null ? inventario.getConsumibleId().getConsumibleDescripcion() : "seleccionado";
            throw new IllegalArgumentException("No hay suficientes unidades disponibles para \"" + nombreCons + "\" (disponibles: " + stockAnterior + ").");
        }

        int idEstado = (registroConsumible.getEstadoSolicitud() != null && registroConsumible.getEstadoSolicitud().getIdEstadoSolicitud() != null)
                ? registroConsumible.getEstadoSolicitud().getIdEstadoSolicitud()
                : 2;
        Cat_Estado_Solicitud estadoSolicitud = cat_Estado_SolicitudRepository.findById(idEstado)
                .orElseThrow(() -> new IllegalArgumentException("No existe el estado de solicitud con ID: " + idEstado));

        registroConsumible.setIdSolicitud(idSolicitudGrupo);
        registroConsumible.setEstadoSolicitud(estadoSolicitud);

        if (idEstado == 2) {
            registroConsumible.setFechaEntrega(null);
        }

        int stockResultante = stockAnterior - solicitadas;
        inventario.setStock(stockResultante);
        inventario.setFechaUltimoMovimiento(OffsetDateTime.now());
        consumiblesInventarioRepository.save(inventario);

        Registro_Consumible guardado = registro_ConsumibleRepository.save(registroConsumible);

        registrarHistorialInventario(
                inventario,
                "SALIDA",
                solicitadas,
                stockAnterior,
                stockResultante,
                "Solicitud de consumible (Folio STE-CON-GTI-" + idSolicitudGrupo + "): " + guardado.getDescripcionRegistro()
        );

        return guardado;
    }

    @Transactional
    @Override
    public Registro_Consumible saveRegistroConsumible(Registro_Consumible registroConsumible) {
        Integer idArea = (registroConsumible.getArea() != null) ? registroConsumible.getArea().getIdArea() : null;
        validarLimiteSolicitudesPorArea(idArea, registroConsumible.getFechaRegistro());

        Integer idSolicitudGrupo = registroConsumible.getIdSolicitud() != null
                ? registroConsumible.getIdSolicitud()
                : registro_ConsumibleRepository.obtenerSiguienteIdSolicitud();
        return guardarItemConsumibleConIdSolicitud(registroConsumible, idSolicitudGrupo);
    }

    @Transactional
    @Override
    public List<Registro_Consumible> saveRegistrosConsumibleMultiples(List<Registro_Consumible> registros) {
        if (registros == null || registros.isEmpty()) {
            throw new IllegalArgumentException("Debes incluir al menos un consumible en la solicitud.");
        }

        // Validar límite anual una sola vez por par (área, año) antes de guardar los artículos
        Set<String> validados = new HashSet<>();
        for (Registro_Consumible item : registros) {
            Integer idArea = (item.getArea() != null) ? item.getArea().getIdArea() : null;
            LocalDate fecha = item.getFechaRegistro();
            int anio = (fecha != null) ? fecha.getYear() : LocalDate.now().getYear();
            String clave = idArea + "-" + anio;
            if (validados.add(clave)) {
                validarLimiteSolicitudesPorArea(idArea, fecha);
            }
        }

        // Todos los artículos de esta solicitud comparten exactamente el mismo id_solicitud
        Integer idSolicitudGrupo = registro_ConsumibleRepository.obtenerSiguienteIdSolicitud();
        List<Registro_Consumible> guardados = new ArrayList<>();

        for (Registro_Consumible item : registros) {
            guardados.add(guardarItemConsumibleConIdSolicitud(item, idSolicitudGrupo));
        }

        return guardados;
    }

    @Override
    public List<RegistroConsumibleDTO> findAllRegistroConsumibleDTO() {
        return registro_ConsumibleRepository.findAllConsumiblesDTO();
    }

    @Override
    public List<RegistroConsumibleDTO> findAllConsumiblesByDateDTO(LocalDate fechaInicio, LocalDate fechaFin) {
        return registro_ConsumibleRepository.findAllConsumiblesByDateDTO(fechaInicio, fechaFin);
    }

    @Override
    public RegistroConsumibleEditarDTO findOneRegistroConsumibleEditar(Integer idRegistroConsumible) {
        return registro_ConsumibleRepository.findOneRegistroConsumibleEditar(idRegistroConsumible);
    }

    @Transactional
    @Override
    public void modificarRegistroConsumible(Integer idRegistroConsumible, RegistroConsumibleEditarDTO dto) {
        Registro_Consumible registro = registro_ConsumibleRepository.findById(idRegistroConsumible)
                .orElseThrow(() -> new RuntimeException("No existe el registro de consumible con ID: " + idRegistroConsumible));

        Cat_Tipo_Consumibles tipoConsumible = cat_Tipo_ConsumiblesRepository.findById(dto.getIdTipoConsumible())
                .orElseThrow(() -> new RuntimeException("No existe el tipo de consumible con ID: " + dto.getIdTipoConsumible()));

        Cat_Consumibles nuevoConsumible = cat_ConsumiblesRepository.findById(dto.getIdConsumible())
                .orElseThrow(() -> new RuntimeException("No existe el consumible con ID: " + dto.getIdConsumible()));

        Cat_Areas area = cat_AreasRepository.findById(dto.getIdArea())
                .orElseThrow(() -> new RuntimeException("No existe el área con ID: " + dto.getIdArea()));

        int estadoActualId = (registro.getEstadoSolicitud() != null && registro.getEstadoSolicitud().getIdEstadoSolicitud() != null)
                ? registro.getEstadoSolicitud().getIdEstadoSolicitud()
                : 2;
        int idEstadoNuevo = dto.getIdEstadoSolicitud() != null ? dto.getIdEstadoSolicitud() : estadoActualId;

        if (estadoActualId == 1 && idEstadoNuevo != 1) {
            throw new IllegalArgumentException("Una solicitud que ya está en estado Atendido no puede cambiarse a otro estado.");
        }

        Cat_Estado_Solicitud estadoSolicitud = cat_Estado_SolicitudRepository.findById(idEstadoNuevo)
                .orElseThrow(() -> new RuntimeException("No existe el estado de solicitud con ID: " + idEstadoNuevo));

        int unidadesAnteriores = registro.getUnidadesSolicitadas() != null ? registro.getUnidadesSolicitadas() : 0;
        int unidadesNuevas = dto.getUnidadesSolicitadas() != null ? dto.getUnidadesSolicitadas() : 1;
        Integer idConsumibleAnterior = registro.getConsumible().getIdConsumible();
        Integer folioMostrar = registro.getIdSolicitud() != null ? registro.getIdSolicitud() : idRegistroConsumible;

        if (idConsumibleAnterior.equals(nuevoConsumible.getIdConsumible())) {
            int diferencia = unidadesNuevas - unidadesAnteriores;
            if (diferencia != 0) {
                Consumibles_Inventario inv = consumiblesInventarioRepository.findByConsumibleId_IdConsumible(idConsumibleAnterior)
                        .orElseThrow(() -> new IllegalArgumentException("El consumible no cuenta con registro en inventario."));
                int stockAnt = inv.getStock() != null ? inv.getStock() : 0;
                if (diferencia > 0 && stockAnt < diferencia) {
                    throw new IllegalArgumentException("No hay suficientes unidades disponibles para aumentar la solicitud (disponibles: " + stockAnt + ").");
                }
                int stockRes = stockAnt - diferencia;
                inv.setStock(stockRes);
                inv.setFechaUltimoMovimiento(OffsetDateTime.now());
                consumiblesInventarioRepository.save(inv);

                registrarHistorialInventario(
                        inv,
                        diferencia > 0 ? "SALIDA" : "ENTRADA",
                        Math.abs(diferencia),
                        stockAnt,
                        stockRes,
                        "Ajuste por edición de registro (Folio STE-CON-GTI-" + folioMostrar + ")"
                );
            }
        } else {
            consumiblesInventarioRepository.findByConsumibleId_IdConsumible(idConsumibleAnterior).ifPresent(invAnt -> {
                int stockAnt = invAnt.getStock() != null ? invAnt.getStock() : 0;
                int stockRes = stockAnt + unidadesAnteriores;
                invAnt.setStock(stockRes);
                invAnt.setFechaUltimoMovimiento(OffsetDateTime.now());
                consumiblesInventarioRepository.save(invAnt);
                registrarHistorialInventario(invAnt, "ENTRADA", unidadesAnteriores, stockAnt, stockRes,
                        "Devolución por cambio de consumible (Folio STE-CON-GTI-" + folioMostrar + ")");
            });

            Consumibles_Inventario invNuevo = consumiblesInventarioRepository.findByConsumibleId_IdConsumible(nuevoConsumible.getIdConsumible())
                    .orElseThrow(() -> new IllegalArgumentException("El nuevo consumible seleccionado no cuenta con registro en inventario."));
            int stockAntNuevo = invNuevo.getStock() != null ? invNuevo.getStock() : 0;
            if (stockAntNuevo < unidadesNuevas) {
                throw new IllegalArgumentException("No hay suficientes unidades disponibles del nuevo consumible (disponibles: " + stockAntNuevo + ").");
            }
            int stockResNuevo = stockAntNuevo - unidadesNuevas;
            invNuevo.setStock(stockResNuevo);
            invNuevo.setFechaUltimoMovimiento(OffsetDateTime.now());
            consumiblesInventarioRepository.save(invNuevo);
            registrarHistorialInventario(invNuevo, "SALIDA", unidadesNuevas, stockAntNuevo, stockResNuevo,
                    "Asignación por edición de registro (Folio STE-CON-GTI-" + folioMostrar + ")");
        }

        LocalDate fechaEntregaFinal = (idEstadoNuevo == 1)
                ? (dto.getFechaEntrega() != null ? dto.getFechaEntrega() : LocalDate.now())
                : null;

        registro.setTipoConsumible(tipoConsumible);
        registro.setConsumible(nuevoConsumible);
        registro.setUnidadesSolicitadas(unidadesNuevas);
        registro.setUnidad(dto.getUnidad());
        registro.setCodigo(dto.getCodigo());
        registro.setNumeroVale(dto.getNumeroVale());
        registro.setDescripcionRegistro(dto.getDescripcionRegistro());
        registro.setArea(area);
        registro.setNumeroArea(dto.getNumeroArea());
        registro.setFechaRegistro(dto.getFechaRegistro());
        registro.setEstadoSolicitud(estadoSolicitud);
        registro.setFechaEntrega(fechaEntregaFinal);

        registro_ConsumibleRepository.save(registro);

        // Si se confirma atención (Atendido) y hay más artículos bajo el mismo id_solicitud, actualizar todos juntos
        if (estadoActualId != 1 && idEstadoNuevo == 1 && registro.getIdSolicitud() != null) {
            List<Registro_Consumible> hermanos = registro_ConsumibleRepository.findByIdSolicitud(registro.getIdSolicitud());
            for (Registro_Consumible hermano : hermanos) {
                if (!hermano.getIdRegistroConsumible().equals(registro.getIdRegistroConsumible())) {
                    hermano.setEstadoSolicitud(estadoSolicitud);
                    hermano.setFechaEntrega(fechaEntregaFinal);
                    hermano.setNumeroVale(dto.getNumeroVale());
                    registro_ConsumibleRepository.save(hermano);
                }
            }
        }
    }

    @Transactional
    @Override
    public void eliminarRegistroConsumible(Integer idRegistroConsumible) {
        Registro_Consumible registro = registro_ConsumibleRepository.findById(idRegistroConsumible)
                .orElseThrow(() -> new RuntimeException("No existe el registro de consumible con ID: " + idRegistroConsumible));

        int unidadesDevueltas = registro.getUnidadesSolicitadas() != null ? registro.getUnidadesSolicitadas() : 0;
        Integer idConsumible = registro.getConsumible().getIdConsumible();
        Integer folioMostrar = registro.getIdSolicitud() != null ? registro.getIdSolicitud() : idRegistroConsumible;

        if (unidadesDevueltas > 0) {
            consumiblesInventarioRepository.findByConsumibleId_IdConsumible(idConsumible).ifPresent(inv -> {
                int stockAnt = inv.getStock() != null ? inv.getStock() : 0;
                int stockRes = stockAnt + unidadesDevueltas;
                inv.setStock(stockRes);
                inv.setFechaUltimoMovimiento(OffsetDateTime.now());
                consumiblesInventarioRepository.save(inv);

                registrarHistorialInventario(
                        inv,
                        "ENTRADA",
                        unidadesDevueltas,
                        stockAnt,
                        stockRes,
                        "Devolución por eliminación de registro (Folio STE-CON-GTI-" + folioMostrar + ")"
                );
            });
        }

        registro_ConsumibleRepository.deleteById(idRegistroConsumible);
    }
}