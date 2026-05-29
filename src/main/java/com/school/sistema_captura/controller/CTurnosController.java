package com.school.sistema_captura.controller;

import com.school.sistema_captura.models.C_Turnos;
import com.school.sistema_captura.services.CTurnosService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // <- Verificar que el puerto sea el correcto del proyecto de Angular
@RequestMapping("/api/turno")
public class CTurnosController {

    private final CTurnosService cTurnosService;

    public CTurnosController(CTurnosService cTurnosService) {
        this.cTurnosService = cTurnosService;
    }

    @GetMapping
    public List<C_Turnos> getAllTurnos(){
        return cTurnosService.getAllTurnos();
    }

    @GetMapping("/{id}")
    public C_Turnos getTurnoById(@PathVariable("id") Long id){
        return cTurnosService.findTurnoById(id).get();
    }

    @PostMapping()
    public C_Turnos createTurno(@RequestBody C_Turnos turno){
        return cTurnosService.createTurno(turno);
    }

    @PutMapping("/{id}")
    public C_Turnos updateTurno(@PathVariable("id") Long id, @RequestBody C_Turnos turno){
        return cTurnosService.updateTurno(id, turno);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id){
        cTurnosService.deleteTurnoById(id);
    }

}
