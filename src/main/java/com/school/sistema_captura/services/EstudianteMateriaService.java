package com.school.sistema_captura.services;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.models.EstudianteMateria;
import com.school.sistema_captura.models.Materia;
import com.school.sistema_captura.repository.EstudianteRepository;
import com.school.sistema_captura.repository.EstudianteMateriaRepository;
import com.school.sistema_captura.repository.MateriaRepository;
import org.springframework.stereotype.Service;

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

    public List<EstudianteMateria> getAllEstudianteMateria(){
        return estudianteMateriaRepository.findAll();
    }

    public Optional<EstudianteMateria> getEstudianteMateriaById(Long id){
        return estudianteMateriaRepository.findById(id);
    }

    public EstudianteMateria createEstudianteMateria(EstudianteMateria estudianteMateria){
        return estudianteMateriaRepository.save(estudianteMateria);
    }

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

    public EstudianteMateria updateAllAboutEstudianteMateria(Long id, EstudianteMateria estudianteMateria){
        EstudianteMateria estudianteMateriaToUpdate = estudianteMateriaRepository.findById(id).get();
        estudianteMateriaToUpdate.setEstudiante_id(estudianteMateria.getEstudiante_id());
        estudianteMateriaToUpdate.setNombre_estudiante(estudianteMateria.getNombre_estudiante());
        estudianteMateriaToUpdate.setApellido_paterno_estudiante(estudianteMateria.getApellido_paterno_estudiante());
        estudianteMateriaToUpdate.setApellido_paterno_estudiante(estudianteMateria.getApellido_materno_estudiante());
        estudianteMateriaToUpdate.setMateria_id(estudianteMateria.getMateria_id());
        estudianteMateriaToUpdate.setNombre_materia(estudianteMateria.getNombre_materia());
        estudianteMateriaToUpdate.setNombre_maestro(estudianteMateria.getNombre_maestro());
        estudianteMateriaToUpdate.setApellido_paterno_maestro(estudianteMateria.getApellido_paterno_maestro());
        estudianteMateriaToUpdate.setApellido_materno_maestro(estudianteMateria.getApellido_materno_maestro());
        estudianteMateriaToUpdate.setCalificacion_parcial1(estudianteMateria.getCalificacion_parcial1());
        estudianteMateriaToUpdate.setCalificacion_parcial2(estudianteMateria.getCalificacion_parcial2());
        estudianteMateriaToUpdate.setCalificacion_parcial3(estudianteMateria.getCalificacion_parcial3());
        estudianteMateriaToUpdate.setCalificacion_final(estudianteMateria.getCalificacion_final());
        estudianteMateriaToUpdate.setStatus(estudianteMateria.getStatus());
        return estudianteMateriaRepository.save(estudianteMateriaToUpdate);
    }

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



    public void deleteEstudianteById(Long id){
        materiaRepository.deleteById(id);
    }
}
