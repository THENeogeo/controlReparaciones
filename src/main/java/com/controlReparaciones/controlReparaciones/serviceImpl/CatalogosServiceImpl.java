package com.controlReparaciones.controlReparaciones.serviceImpl;

import com.controlReparaciones.controlReparaciones.dto.ConsumibleConStockDTO;
import com.controlReparaciones.controlReparaciones.entity.Cat_Areas;
import com.controlReparaciones.controlReparaciones.entity.Cat_Consumibles;
import com.controlReparaciones.controlReparaciones.entity.Cat_Marcas;
import com.controlReparaciones.controlReparaciones.entity.Cat_Modelos;
import com.controlReparaciones.controlReparaciones.entity.Cat_Refacciones;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Consumibles;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Equipos;
import com.controlReparaciones.controlReparaciones.entity.Cat_Tipo_Refaccion;
import com.controlReparaciones.controlReparaciones.entity.Consumibles_Inventario;
import com.controlReparaciones.controlReparaciones.repository.Cat_AreasRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_ConsumiblesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_MarcasRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_ModelosRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_RefaccionesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_ConsumiblesRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_EquiposRepository;
import com.controlReparaciones.controlReparaciones.repository.Cat_Tipo_RefaccionRepository;
import com.controlReparaciones.controlReparaciones.repository.ConsumiblesInventarioRepository;
import com.controlReparaciones.controlReparaciones.service.CatalogosService;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author gramirez25
 */
@Service
public class CatalogosServiceImpl implements CatalogosService {

    @Autowired
    private Cat_AreasRepository areasRepository;

    @Autowired
    private Cat_MarcasRepository marcasRepository;

    @Autowired
    private Cat_ModelosRepository modelosRepository;

    @Autowired
    private Cat_RefaccionesRepository refaccionesRepository;

    @Autowired
    private Cat_Tipo_RefaccionRepository tipoRefaccionRepository;

    @Autowired
    private Cat_Tipo_EquiposRepository tipoEquiposRepository;

    @Autowired
    private Cat_Tipo_ConsumiblesRepository tipoConsumiblesRepository;

    @Autowired
    private Cat_ConsumiblesRepository consumiblesRepository;

    @Autowired
    private ConsumiblesInventarioRepository consumiblesInventarioRepository;

    @Override
    public List<Cat_Areas> findAllAreas() {
        return areasRepository.findAll();
    }

    @Override
    public List<Cat_Marcas> findAllMarcas() {
        return marcasRepository.findAll();
    }

    @Override
    public List<Cat_Modelos> findAllModelos() {
        return modelosRepository.findAll();
    }

    @Override
    public List<Cat_Refacciones> findAllRefacciones() {
        return refaccionesRepository.findAll();
    }

    @Override
    public List<Cat_Tipo_Refaccion> findAllTipoRefaccion() {
        return tipoRefaccionRepository.findAll();
    }

    @Override
    public List<Cat_Tipo_Equipos> findAllTipoEquipos() {
        return tipoEquiposRepository.findAll();
    }

    @Override
    public List<Cat_Tipo_Consumibles> findAllTipoConsumibles() {
        return tipoConsumiblesRepository.findAllByOrderByIdTipoConsumibleAsc();
    }

    @Override
    public List<Cat_Consumibles> findAllConsumibles() {
        return consumiblesRepository.findAllByOrderByIdConsumibleAsc();
    }

    @Override
    public List<Cat_Marcas> listarMarcasPorTipoEquipo(Integer idTipoEquipo) {
        return marcasRepository.findByTipoEquipoIdTipoEquipoAndEstatus(idTipoEquipo, 1);
    }

    @Override
    public List<Cat_Modelos> listarModelosPorMarca(Integer idMarca) {
        return modelosRepository.findByMarcaIdMarcaAndEstatus(idMarca, 1);
    }

    @Override
    public List<Cat_Refacciones> listarRefaccionesPorTipoEquipo(Integer idTipoEquipo) {
        return refaccionesRepository.findByTipoEquipoIdTipoEquipoAndEstatus(idTipoEquipo, 1);
    }

    @Override
    public List<ConsumibleConStockDTO> listarConsumiblesPorTipoConsumible(Integer idTipoConsumible) {
        return consumiblesRepository.findConsumiblesConStockByTipo(idTipoConsumible);
    }

    // Cambiar estatus en catálogos
    @Override
    public Integer updateEstatusTipoEquipo(Integer idTipoEquipo) {
        return tipoEquiposRepository.updateEstatusTipoEquipo(idTipoEquipo);
    }

    @Override
    public Integer updateEstatusMarca(Integer idMarca) {
        return marcasRepository.updateEstatusMarca(idMarca);
    }

    @Override
    public Integer updateEstatusModelo(Integer idModelo) {
        return modelosRepository.updateEstatusModelo(idModelo);
    }

    @Override
    public Integer updateEstatusRefaccion(Integer idRefaccion) {
        return refaccionesRepository.updateEstatusRefaccion(idRefaccion);
    }

    @Override
    public Integer updateEstatusTipoConsumible(Integer idTipoConsumible) {
        return tipoConsumiblesRepository.updateEstatusTipoConsumible(idTipoConsumible);
    }

    @Override
    public Integer updateEstatusConsumible(Integer idConsumible) {
        return consumiblesRepository.updateEstatusConsumible(idConsumible);
    }

    // Agregar a catálogos
    @Override
    public Cat_Tipo_Equipos agregarTipoEquipo(String descripcionTipoEquipo) {
        Cat_Tipo_Equipos equipo = new Cat_Tipo_Equipos();
        equipo.setDescripcion(descripcionTipoEquipo);
        equipo.setEstatus(1);

        return tipoEquiposRepository.save(equipo);
    }

    @Override
    public Cat_Marcas agregarMarca(String descripcionMarca, Integer tipoEquipoId) {
        Cat_Tipo_Equipos tipoEquipo = tipoEquiposRepository.getReferenceById(tipoEquipoId);
        Cat_Marcas marca = new Cat_Marcas();

        marca.setDescripcion(descripcionMarca);
        marca.setTipoEquipo(tipoEquipo);
        marca.setEstatus(1);

        return marcasRepository.save(marca);
    }

    @Override
    public Cat_Modelos agregarModelo(String descripcionModelo, Integer marcaId) {
        Cat_Marcas marca = marcasRepository.getReferenceById(marcaId);
        Cat_Modelos modelo = new Cat_Modelos();

        modelo.setDescripcion(descripcionModelo);
        modelo.setMarca(marca);
        modelo.setEstatus(1);

        return modelosRepository.save(modelo);
    }

    @Override
    public Cat_Refacciones agregarRefaccion(String descripcionRefaccion, Integer tipoEquipoId) {
        Cat_Tipo_Equipos tipoEquipo = tipoEquiposRepository.getReferenceById(tipoEquipoId);
        Cat_Refacciones refaccion = new Cat_Refacciones();

        refaccion.setDescripcion(descripcionRefaccion);
        refaccion.setTipoEquipo(tipoEquipo);
        refaccion.setEstatus(1);

        return refaccionesRepository.save(refaccion);
    }

    @Override
    public Cat_Areas agregarArea(String areaDescripcion) {
        Cat_Areas area = new Cat_Areas();

        area.setDescripcion(areaDescripcion);
        area.setEstatus(1);

        return areasRepository.save(area);
    }

    @Override
    public Cat_Tipo_Consumibles agregarTipoConsumible(String tipoConsumibleDescripcion) {
        Cat_Tipo_Consumibles tipoConsumible = new Cat_Tipo_Consumibles();
        tipoConsumible.setTipoConsumibleDescripcion(tipoConsumibleDescripcion);
        tipoConsumible.setEstatus(1);

        return tipoConsumiblesRepository.save(tipoConsumible);
    }

    @Transactional
    @Override
    public Cat_Consumibles agregarConsumible(String codigo, String descripcion, String unidad, Integer tipoConsumibleId) {
        Cat_Tipo_Consumibles tipoConsumible = tipoConsumiblesRepository.getReferenceById(tipoConsumibleId);
        Cat_Consumibles consumible = new Cat_Consumibles();

        consumible.setConsumibleCodigo(codigo != null ? codigo : "");
        consumible.setConsumibleDescripcion(descripcion);
        consumible.setConsumibleUnidad(unidad != null && !unidad.isBlank() ? unidad : "Pieza");
        consumible.setTipoConsumibleId(tipoConsumible);
        consumible.setEstatus(1);

        Cat_Consumibles guardado = consumiblesRepository.save(consumible);

        // Inicializa su registro en inventario con stock 0
        Consumibles_Inventario inventario = new Consumibles_Inventario();
        inventario.setConsumibleId(guardado);
        inventario.setStock(0);
        inventario.setFechaRegistro(OffsetDateTime.now());
        inventario.setFechaUltimoMovimiento(OffsetDateTime.now());
        consumiblesInventarioRepository.save(inventario);

        return guardado;
    }

    // Edición de los registros de catálogos
    @Override
    public Cat_Tipo_Equipos editarTipoEquipo(Integer tipoEquipoId, String tipoEquipo) {
        Cat_Tipo_Equipos equipo = tipoEquiposRepository.findById(tipoEquipoId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe el tipo de equipo con ID: " + tipoEquipoId
                ));

        equipo.setDescripcion(tipoEquipo);

        return tipoEquiposRepository.save(equipo);
    }

    @Override
    public Cat_Marcas editarMarca(Integer marcaId, String marca) {
        Cat_Marcas catMarca = marcasRepository.findById(marcaId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe la marca con ID: " + marcaId
                ));

        catMarca.setDescripcion(marca);

        return marcasRepository.save(catMarca);
    }

    @Override
    public Cat_Modelos editarModelo(Integer modeloId, String modelo) {
        Cat_Modelos catModelo = modelosRepository.findById(modeloId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe el modelo con ID: " + modeloId
                ));

        catModelo.setDescripcion(modelo);

        return modelosRepository.save(catModelo);
    }

    @Override
    public Cat_Refacciones editarRefaccion(Integer refaccionId, String refaccion) {
        Cat_Refacciones catRefaccion = refaccionesRepository.findById(refaccionId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe la refacción con ID: " + refaccionId
                ));

        catRefaccion.setDescripcion(refaccion);

        return refaccionesRepository.save(catRefaccion);
    }

    @Override
    public Cat_Tipo_Consumibles editarTipoConsumible(Integer tipoConsumibleId, String tipoConsumible) {
        Cat_Tipo_Consumibles catTipo = tipoConsumiblesRepository.findById(tipoConsumibleId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe el tipo de consumible con ID: " + tipoConsumibleId
                ));

        catTipo.setTipoConsumibleDescripcion(tipoConsumible);

        return tipoConsumiblesRepository.save(catTipo);
    }

    @Override
    public Cat_Consumibles editarConsumible(Integer consumibleId, String codigo, String consumible, String unidad) {
        Cat_Consumibles catConsumible = consumiblesRepository.findById(consumibleId)
                .orElseThrow(() -> new RuntimeException(
                        "No existe el consumible con ID: " + consumibleId
                ));

        if (codigo != null) {
            catConsumible.setConsumibleCodigo(codigo);
        }
        catConsumible.setConsumibleDescripcion(consumible);
        if (unidad != null && !unidad.isBlank()) {
            catConsumible.setConsumibleUnidad(unidad);
        }

        return consumiblesRepository.save(catConsumible);
    }

}