package com.school.sistema_captura.services;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.models.EstudianteMateria;
import com.school.sistema_captura.models.Materia;
import com.school.sistema_captura.repository.EstudianteRepository;
import com.school.sistema_captura.repository.EstudianteMateriaRepository;
import com.school.sistema_captura.repository.MateriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteMateriaService {

    private final EstudianteMateriaRepository estudianteMateriaRepository;
    private final MateriaRepository materiaRepository;
    private final EstudianteRepository estudianteRepository;

    public EstudianteMateriaService(EstudianteMateriaRepository estudianteMateriaRepository, MateriaRepository materiaRepository, EstudianteRepository estudianteRepository) {
        this.estudianteMateriaRepository = estudianteMateriaRepository;
        this.materiaRepository = materiaRepository;
        this.estudianteRepository = estudianteRepository;
    }

    @Transactional(readOnly = true)
    public List<EstudianteMateria> getAllEstudianteMateria(){
        return estudianteMateriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<EstudianteMateria> getEstudianteMateriaById(Long id){
        return estudianteMateriaRepository.findById(id);
    }

    @Transactional()
    public EstudianteMateria createEstudianteMateria(EstudianteMateria estudianteMateria){
        return estudianteMateriaRepository.save(estudianteMateria);
    }
    @Transactional()
    public EstudianteMateria initializeEstudianteMateria(Long idEstudiante, Long idMateria){
        Materia materia = materiaRepository.findById(idMateria).get();
        Estudiante estudiante = estudianteRepository.findById(idEstudiante).get();
        EstudianteMateria estudianteMateria = new EstudianteMateria();
        //Poner los datos del estudiante
        estudianteMateria.setEstudiante_id(idEstudiante);
        estudianteMateria.setNombre_estudiante(estudiante.getNombre());
        estudianteMateria.setApellido_paterno_estudiante(estudiante.getApellido_paterno());
        estudianteMateria.setApellido_materno_estudiante(estudiante.getApellido_materno());
        //Poner los datos de la materia
        estudianteMateria.setMateria_id(idMateria);
        estudianteMateria.setNombre_materia(materia.getNombre_materia());
        estudianteMateria.setNombre_maestro(materia.getNombre_maestro());
        estudianteMateria.setApellido_paterno_maestro(materia.getApellido_paterno_maestro());
        estudianteMateria.setApellido_materno_maestro(materia.getApellido_materno_maestro());
        //Los demás datos se dejan vacíos por ser calificaciones ya que estos
        //se añaden de manera paulatina
        return estudianteMateriaRepository.save(estudianteMateria);
    }

    @Transactional()
    public EstudianteMateria updateAllAboutEstudianteMateria(Long id, EstudianteMateria estudianteMateria){
        EstudianteMateria estudianteMateriaToUpdate = estudianteMateriaRepository.findById(id).get();
        Long idEstudiante = estudianteMateria.getEstudiante_id();
        if (idEstudiante != null) {
            Estudiante estudiante = estudianteRepository.findById(idEstudiante).get();
            estudianteMateriaToUpdate.setEstudiante_id(idEstudiante);
            estudianteMateriaToUpdate.setNombre_estudiante(estudiante.getNombre());
            estudianteMateriaToUpdate.setApellido_paterno_estudiante(estudiante.getApellido_paterno());
            estudianteMateriaToUpdate.setApellido_materno_estudiante(estudiante.getApellido_materno());
        }
        Long idMateria = estudianteMateria.getMateria_id();
        if (idMateria != null) {
            Materia materia = materiaRepository.findById(idMateria).get();
            estudianteMateriaToUpdate.setMateria_id(idMateria);
            estudianteMateriaToUpdate.setNombre_materia(materia.getNombre_materia());
            estudianteMateriaToUpdate.setNombre_maestro(materia.getNombre_maestro());
            estudianteMateriaToUpdate.setApellido_paterno_maestro(materia.getApellido_paterno_maestro());
            estudianteMateriaToUpdate.setApellido_materno_maestro(materia.getApellido_materno_maestro());
        }
        estudianteMateriaToUpdate.setCalificacion_parcial1(estudianteMateria.getCalificacion_parcial1());
        estudianteMateriaToUpdate.setCalificacion_parcial2(estudianteMateria.getCalificacion_parcial2());
        estudianteMateriaToUpdate.setCalificacion_parcial3(estudianteMateria.getCalificacion_parcial3());
        estudianteMateriaToUpdate.setCalificacion_final(estudianteMateria.getCalificacion_final());
        estudianteMateriaToUpdate.setStatus(estudianteMateria.getStatus());
        return estudianteMateriaRepository.save(estudianteMateriaToUpdate);
    }

    @Transactional()
    public EstudianteMateria changeEstudianteInfo(Long id, Long idEstudiante){

        EstudianteMateria estudianteMateriaToUpdate = estudianteMateriaRepository.findById(id).get();
        estudianteMateriaToUpdate.setEstudiante_id(idEstudiante);

        Estudiante estudiante = estudianteRepository.findById(idEstudiante).get();
        // Actualización de los datos personales del estudiante
        estudianteMateriaToUpdate.setNombre_estudiante(estudiante.getNombre());
        estudianteMateriaToUpdate.setApellido_paterno_estudiante(estudiante.getApellido_paterno());
        estudianteMateriaToUpdate.setApellido_materno_estudiante(estudiante.getApellido_materno());

        return estudianteMateriaRepository.save(estudianteMateriaToUpdate);
    }

    @Transactional()
    public EstudianteMateria changeMateriaInfo(Long id, Long idMateria){
        //Falta actualizar los datos de la Materia
        EstudianteMateria estudianteMateriaToUpdate = estudianteMateriaRepository.findById(id).get();
        estudianteMateriaToUpdate.setMateria_id(idMateria);

        Materia materia = materiaRepository.findById(idMateria).get();
        // Actualización de los datos restantes de la materia
        estudianteMateriaToUpdate.setNombre_materia(materia.getNombre_materia());
        estudianteMateriaToUpdate.setApellido_paterno_maestro(materia.getApellido_paterno_maestro());
        estudianteMateriaToUpdate.setApellido_materno_maestro(materia.getApellido_materno_maestro());

        return estudianteMateriaRepository.save(estudianteMateriaToUpdate);
    }


    @Transactional()
    public void deleteEstudianteById(Long id){
        estudianteMateriaRepository.deleteById(id);
    }
}
