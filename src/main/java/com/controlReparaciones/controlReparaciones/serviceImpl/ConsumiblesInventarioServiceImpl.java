package com.controlReparaciones.controlReparaciones.serviceImpl;

import com.controlReparaciones.controlReparaciones.dto.HistorialConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroMovimientoConsumiblePeticionDTO;
import com.controlReparaciones.controlReparaciones.entity.Cat_Consumibles;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario_Historial;
import com.controlReparaciones.controlReparaciones.entity.Usuario;
import com.controlReparaciones.controlReparaciones.repository.Cat_ConsumiblesRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioHistorialRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioRepository;
import com.controlReparaciones.controlReparaciones.repository.UsuarioRepository;
import com.controlReparaciones.controlReparaciones.service.ConsumiblesInventarioService;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
public class ConsumiblesInventarioServiceImpl implements ConsumiblesInventarioService {

    @Autowired
    private ConsumiblesInventarioRepository consumiblesInventarioRepository;

    @Autowired
    private ConsumiblesInventarioHistorialRepository consumiblesInventarioHistorialRepository;

    @Autowired
    private Cat_ConsumiblesRepository cat_ConsumiblesRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Integer obtenerIdUsuarioActual(Integer usuarioFallback) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null) {
            Usuario usuario = usuarioRepository.findByUsuarioSession(auth.getName());
            if (usuario != null) {
                return usuario.getId();
            }
        }
        return usuarioFallback != null ? usuarioFallback : 1;
    }

    // =====================================================
    // REGISTRAR ENTRADA DE INVENTARIO
    // =====================================================
    @Transactional
    @Override
    public RegistroMovimientoConsumiblePeticionDTO registrarMovimientoInventario(RegistroMovimientoConsumiblePeticionDTO movimiento) {
        if (movimiento.getConsumibleId() == null) {
            throw new IllegalArgumentException("Debes seleccionar un consumible.");
        }
        if (movimiento.getCantidad() == null || movimiento.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor a 0.");
        }

        Cat_Consumibles consumible = cat_ConsumiblesRepository.findById(movimiento.getConsumibleId())
                .orElseThrow(() -> new IllegalArgumentException("No existe el consumible seleccionado."));

        OffsetDateTime ahora = OffsetDateTime.now();

        Consumibles_Inventario inventario = consumiblesInventarioRepository
                .findByConsumibleId_IdConsumible(consumible.getIdConsumible())
                .orElseGet(() -> {
                    Consumibles_Inventario nuevo = new Consumibles_Inventario();
                    nuevo.setConsumibleId(consumible);
                    nuevo.setStock(0);
                    nuevo.setFechaRegistro(ahora);
                    return nuevo;
                });

        int stockAnterior = inventario.getStock() != null ? inventario.getStock() : 0;
        int cantidadAgregada = movimiento.getCantidad();
        int stockResultante = stockAnterior + cantidadAgregada;

        inventario.setStock(stockResultante);
        inventario.setFechaUltimoMovimiento(ahora);
        Consumibles_Inventario inventarioGuardado = consumiblesInventarioRepository.save(inventario);

        Integer idUsuario = obtenerIdUsuarioActual(movimiento.getUsuarioId());
        String descripcion = (movimiento.getDescripcionMovimiento() != null && !movimiento.getDescripcionMovimiento().isBlank())
                ? movimiento.getDescripcionMovimiento().trim()
                : "Ingreso de piezas en existencia al inventario";

        Consumibles_Inventario_Historial historial = new Consumibles_Inventario_Historial();
        historial.setConsumibleInventario(inventarioGuardado);
        historial.setFecha(ahora);
        historial.setTipoMovimiento("ENTRADA");
        historial.setCantidad(cantidadAgregada);
        historial.setStockAnterior(stockAnterior);
        historial.setStockResultante(stockResultante);
        historial.setDescripcionMovimiento(descripcion);
        historial.setUsuarioId(idUsuario);
        consumiblesInventarioHistorialRepository.save(historial);

        movimiento.setTipoMovimiento("ENTRADA");
        movimiento.setUsuarioId(idUsuario);
        return movimiento;
    }

    // =====================================================
    // OBTENER INVENTARIO
    // =====================================================
    @Override
    public List<InventarioConsumibleDTO> obtenerInventario() {
        return consumiblesInventarioRepository.obtenerInventarioDTO();
    }

    // =====================================================
    // OBTENER HISTORIAL
    // =====================================================
    @Override
    public List<HistorialConsumibleDTO> obtenerHistorial(Integer consumibleId) {
        List<Object[]> filas = consumiblesInventarioHistorialRepository.obtenerHistorial(consumibleId);
        List<HistorialConsumibleDTO> lista = new ArrayList<>();

        for (Object[] row : filas) {
            HistorialConsumibleDTO dto = new HistorialConsumibleDTO();
            dto.setIdInventarioHistorial(toInteger(row[0]));
            dto.setConsumibleInventarioId(toInteger(row[1]));
            dto.setConsumibleId(toInteger(row[2]));
            dto.setConsumibleCodigo(row[3] != null ? row[3].toString() : "");
            dto.setConsumibleDescripcion(row[4] != null ? row[4].toString() : "");
            dto.setFecha(toOffsetDateTime(row[5]));
            dto.setTipoMovimiento(row[6] != null ? row[6].toString() : "");
            dto.setCantidad(toInteger(row[7]));
            dto.setStockAnterior(toInteger(row[8]));
            dto.setStockResultante(toInteger(row[9]));
            dto.setDescripcionMovimiento(row[10] != null ? row[10].toString() : "");
            dto.setUsuarioId(toInteger(row[11]));
            dto.setUsuarioResponsable(row[12] != null ? row[12].toString() : "");
            lista.add(dto);
        }

        return lista;
    }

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

        if (valor instanceof Instant) {
            return ((Instant) valor).atOffset(ZoneOffset.UTC);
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
                    Instant.ofEpochMilli(((Date) valor).getTime()),
                    ZoneOffset.UTC
            );
        }

        throw new IllegalArgumentException(
                "No se puede convertir el valor a OffsetDateTime: "
                + valor.getClass().getName()
        );
    }

}