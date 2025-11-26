package com.idat.pe.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemaDTO {
    
    private Long id;
    
    @NotBlank(message = "El título del tema es obligatorio")
    private String titulo;
    
    private String contenido;
    
    @Positive(message = "La secuencia debe ser un número positivo")
    private Integer secuencia;
    
    @NotNull(message = "El curso es obligatorio")
    private Long cursoId;
    
    private String cursoNombre;
    private Boolean activo;
}