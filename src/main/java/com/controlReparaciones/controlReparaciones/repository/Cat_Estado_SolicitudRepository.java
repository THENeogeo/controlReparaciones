package com.controlReparaciones.controlReparaciones.repository;

import com.controlReparaciones.controlReparaciones.entity.Cat_Estado_Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Cat_Estado_SolicitudRepository extends JpaRepository<Cat_Estado_Solicitud, Integer> {
}