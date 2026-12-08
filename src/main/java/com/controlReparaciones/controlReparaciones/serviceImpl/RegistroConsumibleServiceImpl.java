package com.controlReparaciones.controlReparaciones.serviceImpl;

import com.controlReparaciones.controlReparaciones.entity.Registro_Consumible;
import com.controlReparaciones.controlReparaciones.repository.Registro_ConsumibleRepository;
import com.controlReparaciones.controlReparaciones.service.RegistroConsumibleService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistroConsumibleServiceImpl implements RegistroConsumibleService {

    @Autowired
    private Registro_ConsumibleRepository registroConsumibleRepository;

    @Override
    public List<Registro_Consumible> findAllRegistroConsumible() {
        return registroConsumibleRepository.findAll();
    }

    @Override
    public Registro_Consumible saveRegistroConsumible(Registro_Consumible registroConsumible) {
        if (registroConsumible.getIdRegistroConsumible() != null && registroConsumible.getIdRegistroConsumible() == 0) {
            registroConsumible.setIdRegistroConsumible(null);
        }
        return registroConsumibleRepository.save(registroConsumible);
    }
}