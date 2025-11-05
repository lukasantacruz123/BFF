package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PeliculaDTO;
import com.example.demo.requester.PeliculaRequester;

@Service
public class PeliculaServiceImp implements PeliculaService {

	@Autowired
	private PeliculaRequester peliculaRequester;

	@Override
	public ResponseEntity<PeliculaDTO> agregarPelicula(PeliculaDTO peliculaDTO) throws Exception {
		return peliculaRequester.agregarPelicula(peliculaDTO);

	}

	@Override
	public List<PeliculaDTO> listarPeliculas() throws Exception {
		return peliculaRequester.listarPeliculas();
	}

	@Override
	public void eliminarPelicula(int id) throws Exception {
		Integer idBUscado = new Integer(id);

	}

}
