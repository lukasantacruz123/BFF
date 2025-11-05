package com.example.demo.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class ConfiteriaDTO {

		private int id;
			
		@NotEmpty
		private String nombre;

		
		@NotEmpty
		private String descripcion;

		
		@NotEmpty
		private String precio;

		
	
		public ConfiteriaDTO(@NotEmpty String nombre, @NotEmpty String descripcion, @NotEmpty String precio) {
			super();
			this.nombre = nombre;
			this.descripcion = descripcion;
			this.precio = precio;
		}



	}


