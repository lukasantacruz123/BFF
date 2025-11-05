package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.SalaDTO;

public interface SalaService {

    ResponseEntity<SalaDTO> agregarSala(SalaDTO salaDTO) throws Exception;

    List<SalaDTO> listarSala() throws Exception;

    ResponseEntity<SalaDTO> buscarPorId(int id) throws Exception;

}
