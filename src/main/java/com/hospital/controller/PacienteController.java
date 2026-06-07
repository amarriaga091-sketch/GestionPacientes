package com.hospital.controller;

import com.hospital.entity.PacienteEntity;
import com.hospital.service.PacienteService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;
    
    

    @Operation(summary="Crear paciente")
    @PostMapping
    public PacienteEntity crear(
            @RequestBody PacienteEntity paciente){

        return service.guardar(paciente);
    }
    
    

    @Operation(summary="Listar pacientes")
    @GetMapping
    public List<PacienteEntity> listar(){

        return service.listar();
    }
    
    

    @Operation(summary="Buscar paciente")
    @GetMapping("/{id}")
    public PacienteEntity buscar(
            @PathVariable Long id){

        return service.buscar(id);
    }
    
    

    @Operation(summary="Actualizar paciente")
    @PutMapping("/{id}")
    public PacienteEntity actualizar(
            @PathVariable Long id,
            @RequestBody PacienteEntity paciente){

        return service.actualizar(id,paciente);
    }
    
    

    @Operation(summary="Eliminar paciente")

    @DeleteMapping("/{id}")

    public String eliminar(
            @PathVariable Long id){

        service.eliminar(id);

        return "Paciente eliminado correctamente";
    }

    
}



