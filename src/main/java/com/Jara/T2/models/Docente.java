package com.Jara.T2.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Docente {


    private Long id;

    @NotBlank
    private String nombres;

    @NotBlank
    private String apellidos;

    @Email
    @NotBlank
    private String correo;

    private String telefono;

    @NotBlank
    private String especialidad;

    private LocalDate fechaIngreso;
}
