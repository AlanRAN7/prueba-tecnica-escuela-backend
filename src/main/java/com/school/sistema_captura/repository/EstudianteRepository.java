package com.school.sistema_captura.repository;

import com.school.sistema_captura.models.C_Turnos;
import com.school.sistema_captura.models.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    List<Estudiante> getAllByTurnoId(Integer turno);
}
