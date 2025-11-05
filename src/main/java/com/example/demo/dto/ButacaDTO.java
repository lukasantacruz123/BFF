package com.example.demo.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class ButacaDTO {
	
	
    private Integer id;
    @NotEmpty
    private int fila;
    @NotEmpty
    private int numero;
    @NotEmpty
    private String estado;
    public ButacaDTO(Integer id, int fila, int numero, String estado) {
        this.id = id;
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
    }


    public ButacaDTO() {}

    
}
