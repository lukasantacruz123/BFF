package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.FuncionDTO;
import com.example.demo.dto.FuncionDiaDTO;

public interface FuncionService {

    ResponseEntity<FuncionDTO> agregarFuncion(FuncionDTO funcionDTO) throws Exception;

    List<FuncionDTO> listarFuncion() throws Exception;

    ResponseEntity<Void> eliminarFuncion(int id) throws Exception;

    ResponseEntity<FuncionDTO> obtenerPorId(int id) throws Exception;

    ResponseEntity<List<FuncionDiaDTO>> obtenerPorPeliculaId(int peliculaId) throws Exception;
}
