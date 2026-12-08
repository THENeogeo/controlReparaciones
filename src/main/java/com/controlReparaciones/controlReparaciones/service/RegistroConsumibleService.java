package com.controlReparaciones.controlReparaciones.service;

import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import java.util.List;

public interface RegistroConsumibleService {

    public List<Registro_Consumible> findAllRegistroConsumible();

    public Registro_Consumible saveRegistroConsumible(Registro_Consumible registroConsumible);
}