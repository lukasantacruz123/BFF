package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.ConfiteriaDTO;


public interface ConfiteriaService {
	
    List<ConfiteriaDTO> listarConfiteria() throws Exception;
    
	public ResponseEntity<ConfiteriaDTO> agregarConfiteria(ConfiteriaDTO confiteriaDTO ) throws Exception;

	public void eliminarConfiteria(int id) throws Exception;


}
