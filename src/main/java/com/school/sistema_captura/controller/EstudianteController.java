package com.school.sistema_captura.controller;

import com.school.sistema_captura.models.Estudiante;
import com.school.sistema_captura.services.EstudianteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // <- Verificar que el puerto sea el correcto del proyecto de Angular
@RequestMapping("/api/estudiante")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/all")
    public List<Estudiante> getAllEstudiantes(){
        return estudianteService.getAllEstudiantes();
    }
    @GetMapping("/matutino")
    public List<Estudiante> getAllEstudiantesMatutino(){
        return estudianteService.getAllByTurnoMatutino();
    }
    @GetMapping("/vespertino")
    public List<Estudiante> getAllEstudiantesVespertino(){
        return estudianteService.getAllByTurnoVespertino();
    }
    @GetMapping("/diurno")
    public List<Estudiante> getAllEstudiantesDiurno(){
        return estudianteService.getAllByTurnoDiurno();
    }
    @GetMapping("/{id}")
    public Estudiante getEstudianteById(@PathVariable("id") Long id){
        return estudianteService.getEstudianteById(id).get();
    }

    @PostMapping()
    // produces  =
    public Estudiante createEstudiante(@RequestBody Estudiante estudiante){
        return estudianteService.createEstudiante(estudiante);
    }

    @PutMapping("/{id}")
    public Estudiante updateEstudiante(@PathVariable("id") Long id, @RequestBody Estudiante estudiante){
        return estudianteService.updateEstudiante(id, estudiante);
    }

    @DeleteMapping("/{id}")
    public void deleteEstudiante(@PathVariable("id") Long id){
        estudianteService.deleteEstudianteById(id);
    }

}
