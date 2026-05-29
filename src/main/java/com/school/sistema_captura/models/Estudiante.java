package com.school.sistema_captura.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/*@Data -> Investigar después */
@Entity
@Table(name = "estudiante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {
    @Id
    @Column(name = "estudiante_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estudiante_id;

    @Column(name = "nombre")
    @NotBlank(message = "El estudiante debe de tener un nombre") // -> Request y Response recomendable poner en su lugar Not Null
    private String nombre;

    @Column(name = "apellido_paterno")
    @NotBlank(message = "El estudiante debe de llevar un apellido paterno")
    private String apellido_paterno;

    @Column(name = "apellido_materno")
    @NotBlank(message = "El estudiante debe de llevar un apellido materno")
    private String apellido_materno;

    @Column(name = "turno_id")
    private Integer turnoId; // -> 0 = Matutino  || 1 = Vespertino || 2 = Diurno

    @Column(name = "telefono")
    private String telefono;

}
