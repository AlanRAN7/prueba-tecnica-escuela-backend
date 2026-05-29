package com.school.sistema_captura.repository;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.models.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Long> {

}
