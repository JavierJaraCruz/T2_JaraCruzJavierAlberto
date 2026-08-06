package com.Jara.T2.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@Entity
@Table(name = "docente")
@NoArgsConstructor
@AllArgsConstructor
public class DocenteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombres;

    private String apellidos;

    private String correo;

    private String telefono;

    private String especialidad;

    private LocalDate fechaIngreso;


}
