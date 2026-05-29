package com.school.sistema_captura.repository;

import com.school.sistema_captura.models.C_Turnos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CTurnosRepository extends JpaRepository<C_Turnos, Long> {

}
