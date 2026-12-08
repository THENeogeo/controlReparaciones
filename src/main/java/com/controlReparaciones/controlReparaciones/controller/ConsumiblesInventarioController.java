package com.controlReparaciones.controlReparaciones.controller;

import com.controlReparaciones.controlReparaciones.dto.HistorialConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.InventarioConsumibleDTO;
import com.controlReparaciones.controlReparaciones.dto.RegistroMovimientoConsumiblePeticionDTO;
import com.controlReparaciones.controlReparaciones.service.ConsumiblesInventarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumibles-inventario")
public class ConsumiblesInventarioController {

    @Autowired
    private ConsumiblesInventarioService consumiblesInventarioService;

    @GetMapping("/obtenerInventario")
    public ResponseEntity<List<InventarioConsumibleDTO>> obtenerInventario() {
        try {
            List<InventarioConsumibleDTO> result = consumiblesInventarioService.obtenerInventario();
            if (result.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/agregarExistencias")
    public ResponseEntity<?> agregarExistencias(@RequestBody RegistroMovimientoConsumiblePeticionDTO movimiento) {
        try {
            RegistroMovimientoConsumiblePeticionDTO guardado = consumiblesInventarioService.registrarMovimientoInventario(movimiento);
            return new ResponseEntity<>(guardado, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/obtenerHistorial/{consumibleId}")
    public ResponseEntity<List<HistorialConsumibleDTO>> obtenerHistorial(@PathVariable Integer consumibleId) {
        try {
            List<HistorialConsumibleDTO> result = consumiblesInventarioService.obtenerHistorial(consumibleId);
            if (result.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}