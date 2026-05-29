package com.school.sistema_captura.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "c_turnos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class C_Turnos {
    @Id
    @Column(name = "turno_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long turno_id;

    @Column(name = "nombre")
    @NotBlank(message = "El turno tiene que tener nombre")
    private String nombre;

    @Column(name = "horario")
    @NotBlank(message = "El turno tiene que tener un rango de horario. Ejem: 8:00 am - 5:00 pm")
    private String horario;
}
