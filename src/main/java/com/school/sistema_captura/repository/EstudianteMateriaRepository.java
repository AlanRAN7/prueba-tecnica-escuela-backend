package com.school.sistema_captura.repository;

import com.school.sistema_captura.models.EstudianteMateria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteMateriaRepository extends JpaRepository<EstudianteMateria, Long> {

}
