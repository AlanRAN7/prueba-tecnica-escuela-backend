package com.school.sistema_captura.services;

import com.school.sistema_captura.models.C_Turnos;
import com.school.sistema_captura.repository.CTurnosRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//CREATE, UPDATE, READ, DELETE, READ BY ID

@Service

public class CTurnosService {

    private final CTurnosRepository cTurnosRepository;

    public CTurnosService(CTurnosRepository cTurnosRepository) {
        this.cTurnosRepository = cTurnosRepository;
    }

    @Transactional(readOnly = true)
    public List<C_Turnos> getAllTurnos(){
        return cTurnosRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<C_Turnos> findTurnoById(Long id){
        return cTurnosRepository.findById(id);
    }

    @Transactional()
    public C_Turnos createTurno(C_Turnos cTurnos){
        return cTurnosRepository.save(cTurnos);
    }

    @Transactional()
    public C_Turnos updateTurno(Long id, C_Turnos cTurnos){
        C_Turnos cTurnosToUpdate = cTurnosRepository.findById(id).get();

        cTurnosToUpdate.setNombre(cTurnos.getNombre());
        cTurnosToUpdate.setHorario(cTurnos.getHorario());

        return cTurnosRepository.save(cTurnosToUpdate);
    }
    @Transactional()
    public void deleteTurnoById(Long id){
        cTurnosRepository.deleteById(id);
    }
}
