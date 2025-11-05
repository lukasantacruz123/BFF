package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PeliculaDTO;
import com.example.demo.service.PeliculaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pelicula")
public class PeliculaController {

	
	@Autowired
	private PeliculaService peliculaService;
	
	
	@RequestMapping(value="/agregar", method={RequestMethod.POST})
	public ResponseEntity<PeliculaDTO> persistirPelicula (@Valid @RequestBody PeliculaDTO peliculaDTO ) throws Exception{
		
		peliculaService.agregarPelicula(peliculaDTO);

		return new ResponseEntity<PeliculaDTO>(peliculaDTO, HttpStatus.CREATED);
	}

	@RequestMapping(value="/mostrar", method=RequestMethod.GET)
	public ResponseEntity<List<PeliculaDTO>> getPeliculas() throws Exception {
	    List<PeliculaDTO> peliculas = peliculaService.listarPeliculas();
	    return new ResponseEntity<>(peliculas, HttpStatus.OK);
	}
	
	@RequestMapping(value="/eliminar/{id}", method=RequestMethod.DELETE)
	public ResponseEntity<Void> eliminarPelicula(@PathVariable int id) throws Exception {
	    peliculaService.eliminarPelicula(id);
	    return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
	}


	
}
