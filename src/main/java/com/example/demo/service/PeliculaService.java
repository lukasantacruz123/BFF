package com.example.demo.service;

import java.util.List;
import org.springframework.http.ResponseEntity;

import com.example.demo.dto.PeliculaDTO;



public interface PeliculaService {

	public ResponseEntity<PeliculaDTO> agregarPelicula(PeliculaDTO peliculaDTO ) throws Exception;
	
	List<PeliculaDTO> listarPeliculas() throws Exception;
    
	public void eliminarPelicula(int id) throws Exception;


}
