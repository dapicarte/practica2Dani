package com.practica2.practica2Dani.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @NotBlank(message = "El nombre no puede ser vacio")
    @Size(min = 5, max = 50, message = "El nombre debe estar entre 5 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El correo no puede ser vacio")
    @Size(min = 5, max = 50, message = "El correo debe estar entre 20 y 60 caracteres")
    private String correo;

    @Min(value = 1, message = "El valor no puede ser menor que 1")
    @Max(value = 90, message = "El valor no puede ser mayor que 90")
    private int edad;
}
