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

import com.example.demo.dto.ConfiteriaDTO;


@Service
public class ConfiteriaRequesterImp implements ConfiteriaRequester{

	
	@Value("${pathBase}")
	private String urlBase;
	
	private String pathAgregar ="/confiteria/agregar";
	private String pathListar ="/confiteria/mostrar";
	private String pathEliminar ="/confiteria/eliminar";
	
	private final RestTemplate restTemplate;
	
	public ConfiteriaRequesterImp(RestTemplateBuilder builder) {
		this.restTemplate = builder.build();
	
	}
	
	
	@Override
	public ResponseEntity<ConfiteriaDTO> persistirConfiteria(ConfiteriaDTO confiteriaDTO) throws Exception {
		
		HttpEntity<ConfiteriaDTO> entity = new HttpEntity<ConfiteriaDTO>(confiteriaDTO);
		
		String path = urlBase.concat(pathAgregar);
		
		ResponseEntity<ConfiteriaDTO> respConfiteria = this.restTemplate.exchange(path, HttpMethod.POST,entity , ConfiteriaDTO.class);

		return respConfiteria;		
		
	}
	
	   @Override
	    public List<ConfiteriaDTO> listarConfiterias() throws Exception {
	        String path = urlBase.concat(pathListar);

	        ResponseEntity<ConfiteriaDTO[]> response = restTemplate.exchange(
	                path, HttpMethod.GET, null, ConfiteriaDTO[].class);

	        // Convertimos el array a lista
	        List<ConfiteriaDTO> confiterias = Arrays.asList(response.getBody());

	        return confiterias;
	    }
	   
	   @Override
	   public ResponseEntity<Void> eliminarConfiteria(Long id) throws Exception {
	       String path = urlBase.concat(pathEliminar).concat(id.toString());

	       ResponseEntity<Void> response = restTemplate.exchange(
	               path, HttpMethod.DELETE, null, Void.class);

	       return response;
	   }




}
