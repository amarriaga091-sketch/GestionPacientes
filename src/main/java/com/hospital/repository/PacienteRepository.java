package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.entity.PacienteEntity;

public interface PacienteRepository
extends JpaRepository<PacienteEntity, Long>{

}