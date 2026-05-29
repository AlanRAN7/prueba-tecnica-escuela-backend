package com.school.sistema_captura.services;

import com.school.sistema_captura.models.C_Turnos;
import com.school.sistema_captura.repository.CTurnosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//CREATE, UPDATE, READ, DELETE, READ BY ID

@Service

public class CTurnosService {

    private final CTurnosRepository cTurnosRepository;

    public CTurnosService(CTurnosRepository cTurnosRepository) {
        this.cTurnosRepository = cTurnosRepository;
    }

    public List<C_Turnos> getAllTurnos(){
        return cTurnosRepository.findAll();
    }

    public Optional<C_Turnos> findTurnoById(Long id){
        return cTurnosRepository.findById(id);
    }

    public C_Turnos createTurno(C_Turnos cTurnos){
        return cTurnosRepository.save(cTurnos);
    }
    public C_Turnos updateTurno(Long id, C_Turnos cTurnos){
        C_Turnos cTurnosToUpdate = cTurnosRepository.findById(id).get();

        cTurnosToUpdate.setNombre(cTurnos.getNombre());
        cTurnosToUpdate.setHorario(cTurnos.getHorario());

        return cTurnosRepository.save(cTurnosToUpdate);
    }

    public void deleteTurnoById(Long id){
        cTurnosRepository.deleteById(id);
    }
}
