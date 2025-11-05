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

import com.example.demo.dto.ConfiteriaDTO;
import com.example.demo.service.ConfiteriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/confiteria")
public class ConfiteriaController {

	@Autowired
	private ConfiteriaService confiteriaService;

	@RequestMapping(value = "/agregar", method = { RequestMethod.POST })
	public ResponseEntity<ConfiteriaDTO> persistirConfiteria(@Valid @RequestBody ConfiteriaDTO confiteriaDTO)
			throws Exception {

		confiteriaService.agregarConfiteria(confiteriaDTO);

		return new ResponseEntity<ConfiteriaDTO>(confiteriaDTO, HttpStatus.CREATED);
	}

	@RequestMapping(value = "/mostrar", method = RequestMethod.GET)
	public ResponseEntity<List<ConfiteriaDTO>> getConfiterias() throws Exception {
		List<ConfiteriaDTO> confiterias = confiteriaService.listarConfiteria();
		return new ResponseEntity<>(confiterias, HttpStatus.OK);
	}

	@RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
	public ResponseEntity<Void> eliminarConfiteria(@PathVariable int id) throws Exception {
		confiteriaService.eliminarConfiteria(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

}
