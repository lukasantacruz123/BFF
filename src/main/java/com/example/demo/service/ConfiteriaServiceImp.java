package com.example.demo.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ConfiteriaDTO;
import com.example.demo.requester.ConfiteriaRequester;


@Service
public class ConfiteriaServiceImp implements ConfiteriaService {

    @Autowired
    private ConfiteriaRequester confiteriaRequester;


    @Override
	public ResponseEntity<ConfiteriaDTO> agregarConfiteria(ConfiteriaDTO confiteriaDTO) throws Exception {
		return confiteriaRequester.persistirConfiteria(confiteriaDTO);
  
	}

	
	@Override
	public List<ConfiteriaDTO> listarConfiteria() throws Exception {
	    return confiteriaRequester.listarConfiterias(); 
	}

   
    
	@Override
	public void eliminarConfiteria(int id) throws Exception {
		Integer idBuscado = new Integer(id);
		
	}
    

}
