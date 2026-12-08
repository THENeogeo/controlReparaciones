package com.controlReparaciones.controlReparaciones.controller;

import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import com.controlReparaciones.controlReparaciones.service.RegistroConsumibleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/registro-consumible")
public class RegistroConsumibleController {

    @Autowired
    private RegistroConsumibleService registroConsumibleService;

    @PostMapping("/guardarRegistroConsumible")
    public ResponseEntity<Registro_Consumible> saveRegistroConsumible(@RequestBody Registro_Consumible registroConsumible) {
        try {
            Registro_Consumible nuevoRegistro = registroConsumibleService.saveRegistroConsumible(registroConsumible);
            return new ResponseEntity<>(nuevoRegistro, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}