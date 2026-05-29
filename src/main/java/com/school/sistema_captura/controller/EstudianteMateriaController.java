package com.school.sistema_captura.controller;

import com.school.sistema_captura.models.EstudianteMateria;
import com.school.sistema_captura.services.EstudianteMateriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // <- Verificar que el puerto sea el correcto del proyecto de Angular
@RequestMapping("/api/estudiante-materia")
public class EstudianteMateriaController {

    private final EstudianteMateriaService estudianteMateriaService;

    public EstudianteMateriaController(EstudianteMateriaService estudianteMateriaService) {
        this.estudianteMateriaService = estudianteMateriaService;
    }

    @GetMapping()
    public List<EstudianteMateria> getAllEstudianteMateria(){
        return estudianteMateriaService.getAllEstudianteMateria();
    }

    @GetMapping("/{id}")
    public EstudianteMateria getEstudianteMateriaById(@PathVariable("id") Long id){
        return estudianteMateriaService.getEstudianteMateriaById(id).get();
    }

    @PostMapping
    public EstudianteMateria createEstudianteMateria(@RequestBody EstudianteMateria estudianteMateria){
        return estudianteMateriaService.createEstudianteMateria(estudianteMateria);
    }
    @PostMapping("/initialize/{idEstudiante}/{idMateria}")
    public EstudianteMateria initializeEstudianteMateria(@PathVariable("idEstudiante") Long idEstudiante, @PathVariable("idMateria") Long idMateria){
        return estudianteMateriaService.initializeEstudianteMateria(idEstudiante, idMateria);
    }

    @PutMapping("/{id}")
    public EstudianteMateria updateEstudianteMateria(@PathVariable("id") Long id, @RequestBody EstudianteMateria estudianteMateria){
        return estudianteMateriaService.updateAllAboutEstudianteMateria(id, estudianteMateria);
    }

    @PutMapping("/change-estudiante/{id}/{idEstudiante}")
    public EstudianteMateria changeEstudiante(@PathVariable("id") Long id, @PathVariable("idEstudiante") Long idEstudiante){
        return estudianteMateriaService.changeEstudianteInfo(id, idEstudiante);
    }

    @PutMapping("/change-materia/{id}/{idMateria}")
    public EstudianteMateria changeMateria(@PathVariable("id") Long id, @PathVariable("idMateria") Long idMateria){
        return estudianteMateriaService.changeMateriaInfo(id, idMateria);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id){
        estudianteMateriaService.deleteEstudianteById(id);
    }
}
