package com.school.sistema_captura.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


// Es el pivote de estudiante_materia
@Entity
@Table(name = "estudiante_materia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteMateria {

    @Id
    @Column(name = "estudiante_materia_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estudiante_materia_id;

    @Column(name = "estudiante_id")
    @NotNull(message = "Debe de contener el ID del estudiante")
    private Long estudiante_id;

    @Column(name = "nombre_estudiante")
    @NotBlank(message = "Debe de contener el nombre del estudiante")
    private String nombre_estudiante;

    @Column(name = "apellido_paterno_estudiante")
    @NotBlank(message = "Debe de contener el apellido paterno del estudiante")
    private String apellido_paterno_estudiante;

    @Column(name = "apellido_materno_estudiante")
    @NotBlank(message = "Debe de contener el apellido materno del estudiante")
    private String apellido_materno_estudiante;

    @Column(name = "materia_id")
    @NotNull(message = "Debe de contener el ID de la materia")
    private Long materia_id;

    @Column(name = "nombre_materia")
    @NotBlank(message = "La materia debe de tener un nombre")
    private String nombre_materia;

    @Column(name = "nombre_maestro")
    @NotBlank(message = "La materia debe de tener el nombre del maestro")
    private String nombre_maestro;

    @Column(name = "apellido_paterno_maestro")
    @NotBlank(message = "La materia debe de tener el apellido paterno del maestro")
    private String apellido_paterno_maestro;

    @Column(name = "apellido_materno_maestro")
    @NotBlank(message = "La materia debe de tener el apellido materno del maestro")
    private String apellido_materno_maestro;

    @Column(name = "calificacion_parcial1")
    private Double calificacion_parcial1;

    @Column(name = "calificacion_parcial2")
    private Double calificacion_parcial2;

    @Column(name = "calificacion_parcial3")
    private Double calificacion_parcial3;

    @Column(name = "calificacion_final")
    private Double calificacion_final;

    @Column(name = "status")
    private Boolean status;
}
