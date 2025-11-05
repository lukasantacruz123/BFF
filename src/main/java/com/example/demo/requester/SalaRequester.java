package com.example.demo.requester;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.SalaDTO;

public interface SalaRequester {
    ResponseEntity<SalaDTO> agregarSala(SalaDTO salaDTO) throws Exception;
    List<SalaDTO> listarSala() throws Exception;
    ResponseEntity<SalaDTO> buscarPorId(int id) throws Exception;
}
