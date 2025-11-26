package com.idat.pe.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO {
    
    private Long id;
    
    @NotBlank(message = "El nombre del curso es obligatorio")
    private String nombre;
    
    private String descripcion;
    private Boolean activo;
    private Integer cantidadTemas;
}