package com.hospital.service;

import java.util.List;
import com.hospital.dto.PacienteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.entity.PacienteEntity;
import com.hospital.repository.PacienteRepository;


@Service
public class PacienteService {
	public PacienteDTO convertirADTO(PacienteEntity paciente) {
	    return new PacienteDTO(
	        paciente.getId(),
	        paciente.getNombre(),
	        paciente.getEdad(),
	        paciente.getCorreo(),
	        paciente.getTelefono()
	    );
	}

    @Autowired
    private PacienteRepository repo;

    public PacienteEntity guardar(
            PacienteEntity paciente){

        return repo.save(paciente);
    }

    public List<PacienteEntity> listar(){

        return repo.findAll();
    }

    public PacienteEntity buscar(
            Long id){

        return repo.findById(id)

                .orElseThrow(

                        ()->new RuntimeException(
                                "Paciente no encontrado")

                );
    }

    public PacienteEntity actualizar(
            Long id,
            PacienteEntity paciente){

        paciente.setId(id);

        return repo.save(paciente);
    }

    public void eliminar(
            Long id){

        repo.deleteById(id);
    }
    
    
    
    
}