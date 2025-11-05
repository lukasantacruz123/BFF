package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Data;

@Data
public class SalaDTO {

	private int id;

    @NotNull
    @Positive
    private Integer capacidad;

    @NotNull
    @Positive
    private Integer filas;

    @NotNull
    @Positive
    private Integer numero;

    @NotBlank
    private String estado;


	public SalaDTO(@NotEmpty int capacidad, @NotEmpty int filas, @NotEmpty int numero, @NotEmpty String estado) {
		super();
		this.capacidad = capacidad;
		this.filas = filas;
		this.numero = numero;
		this.estado = estado;
	}
	
}
