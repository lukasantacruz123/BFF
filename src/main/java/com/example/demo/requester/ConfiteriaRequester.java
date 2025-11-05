package com.example.demo.requester;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.ConfiteriaDTO;


public interface ConfiteriaRequester {
	
    List<ConfiteriaDTO> listarConfiterias() throws Exception;

	public ResponseEntity<ConfiteriaDTO> persistirConfiteria(ConfiteriaDTO confiteriaDTO) throws Exception;

	ResponseEntity<Void> eliminarConfiteria(Long id) throws Exception;
	
}
