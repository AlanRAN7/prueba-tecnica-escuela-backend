package com.school.sistema_captura.services;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
public class EstudianteService {
    // @Autowired -> Injector de dependencias
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getAllEstudiantes(){
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> getEstudianteById(Long id){
        return estudianteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getAllByTurnoMatutino(){
        return estudianteRepository.getAllByTurnoId(1);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getAllByTurnoVespertino(){
        return estudianteRepository.getAllByTurnoId(2);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getAllByTurnoDiurno(){
        return estudianteRepository.getAllByTurnoId(3);
    }

    @Transactional()
    public Estudiante createEstudiante(Estudiante estudiante){
        return estudianteRepository.save(estudiante);
    }

    @Transactional()
    public Estudiante updateEstudiante(Long id, Estudiante estudiante){
        Estudiante estudianteToUpdate = estudianteRepository.findById(id).get();

        estudianteToUpdate.setNombre(estudiante.getNombre());
        estudianteToUpdate.setApellido_paterno(estudiante.getApellido_paterno());
        estudianteToUpdate.setApellido_materno(estudiante.getApellido_materno());
        estudianteToUpdate.setTurnoId(estudiante.getTurnoId());
        estudianteToUpdate.setTelefono(estudiante.getTelefono());

        return estudianteRepository.save(estudianteToUpdate);
    }
  @Transactional()
    public void deleteEstudianteById(Long id){
        estudianteRepository.deleteById(id);
    }
}
