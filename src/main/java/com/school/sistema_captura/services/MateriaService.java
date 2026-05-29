package com.school.sistema_captura.services;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.models.Materia;
import com.school.sistema_captura.repository.EstudianteRepository;
import com.school.sistema_captura.repository.MateriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaService {

    private final MateriaRepository materiaRepository;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    public List<Materia> getAllMaterias(){
        return materiaRepository.findAll();
    }

    public Optional<Materia> getMateriaById(Long id){
        return materiaRepository.findById(id);
    }

    public Materia createMateria(Materia materia){
        return materiaRepository.save(materia);
    }

    public Materia updateMateria(Long id, Materia materia){
        Materia materiaToUpdate = materiaRepository.findById(id).get();

        materiaToUpdate.setNombre_materia(materia.getNombre_materia());
        materiaToUpdate.setNombre_maestro(materia.getNombre_maestro());
        materiaToUpdate.setApellido_paterno_maestro(materia.getApellido_paterno_maestro());
        materiaToUpdate.setApellido_materno_maestro(materia.getApellido_materno_maestro());
        materiaToUpdate.setEmail(materia.getEmail());
        materiaToUpdate.setTelefono_maestro(materia.getTelefono_maestro());
        materiaToUpdate.setStatus(materia.getStatus());

        return materiaRepository.save(materiaToUpdate);
    }

    public void deleteMateriaById(Long id){
        materiaRepository.deleteById(id);
    }
}
