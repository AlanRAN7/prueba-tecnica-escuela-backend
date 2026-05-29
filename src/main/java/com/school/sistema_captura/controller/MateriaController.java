package com.school.sistema_captura.controller;

import com.school.sistema_captura.models.Materia;
import com.school.sistema_captura.repository.MateriaRepository;
import com.school.sistema_captura.services.MateriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200") // <- Verificar que el puerto sea el correcto del proyecto de Angular
@RequestMapping("/api/materia")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping
    public List<Materia> getAllMaterias(){
        return materiaService.getAllMaterias();
    }

    @GetMapping("/{id}")
    public Materia getMateriaById(@PathVariable("id") Long id){
        return materiaService.getMateriaById(id).get();
    }

    @PostMapping
    public Materia createMateria(@RequestBody Materia materia){
        return materiaService.createMateria(materia);
    }

    @PutMapping("/{id}")
    public Materia updateMateria(@PathVariable("id") Long id, @RequestBody Materia materia){
        return materiaService.updateMateria(id, materia);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id") Long id){
        materiaService.deleteMateriaById(id);
    }
}
