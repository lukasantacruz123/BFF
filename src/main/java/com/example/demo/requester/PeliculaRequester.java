package com.example.demo.requester;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.PeliculaDTO;

public interface PeliculaRequester {
	
	public ResponseEntity<PeliculaDTO> agregarPelicula(PeliculaDTO peliculaDTO) throws Exception;
	
	List<PeliculaDTO> listarPeliculas() throws Exception;

	ResponseEntity<Void> eliminarPelicula(Long id) throws Exception;

}
