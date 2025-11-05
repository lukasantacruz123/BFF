package com.example.demo.dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class PeliculaDTO {

		private int id;
			
		@NotEmpty
		private String titulo;

		
		@NotEmpty
		private String genero;

		
		@NotEmpty
		private String duracion;
	
		@NotEmpty
		private String director;
		

		public PeliculaDTO( @NotEmpty String titulo, @NotEmpty String genero, @NotEmpty String duracion,
				@NotEmpty String director) {
			super();
			this.titulo = titulo;
			this.genero = genero;
			this.duracion = duracion;
			this.director = director;
		}



	}


