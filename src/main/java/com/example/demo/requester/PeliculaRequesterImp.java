package com.example.demo.requester;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.PeliculaDTO;


@Service
public class PeliculaRequesterImp implements PeliculaRequester{

	
	@Value("${pathBase}")
	private String urlBase;
	
	private String pathAgregar ="/pelicula/agregar";
	private String pathListar ="/pelicula/mostrar";
	private String pathEliminar ="/pelicula/eliminar";

	
	private final RestTemplate restTemplate;
	
	public PeliculaRequesterImp(RestTemplateBuilder builder) {
		this.restTemplate = builder.build();
	
	}
	
	
	@Override
	public ResponseEntity<PeliculaDTO> agregarPelicula(PeliculaDTO peliculaDTO) throws Exception {
		
		HttpEntity<PeliculaDTO> entity = new HttpEntity<PeliculaDTO>(peliculaDTO);
		
		String path = urlBase.concat(pathAgregar);
		
		ResponseEntity<PeliculaDTO> respPersona = this.restTemplate.exchange(path, HttpMethod.POST,entity , PeliculaDTO.class);

		return respPersona;		
		
	}
	
	   @Override
	    public List<PeliculaDTO> listarPeliculas() throws Exception {
	        String path = urlBase.concat(pathListar);

	        ResponseEntity<PeliculaDTO[]> response = restTemplate.exchange(
	                path, HttpMethod.GET, null, PeliculaDTO[].class);

	        // Convertimos el array a lista
	        List<PeliculaDTO> peliculas = Arrays.asList(response.getBody());

	        return peliculas;
	    }
	   
	   @Override
	   public ResponseEntity<Void> eliminarPelicula(Long id) throws Exception {
	       String path = urlBase.concat(pathEliminar).concat(id.toString());

	       ResponseEntity<Void> response = restTemplate.exchange(
	               path, HttpMethod.DELETE, null, Void.class);

	       return response;
	   }




}
