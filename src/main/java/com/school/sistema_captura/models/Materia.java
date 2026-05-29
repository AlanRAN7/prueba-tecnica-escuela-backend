package com.school.sistema_captura.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "materia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Materia {

    @Id
    @Column(name = "materia_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @Column(name = "email", unique = true)
    @Email(message = "Debe de ser un email válido")
    private String email;

    @Column(name = "telefono_maestro", unique = true)
    @Email(message = "Debe de ser un email válido")
    private String telefono_maestro;

    @Column(name = "status", unique = true)
    private Boolean status;

}
