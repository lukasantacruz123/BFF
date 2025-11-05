package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.SalaDTO;
import com.example.demo.service.SalaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bff/sala")
public class SalaController {

    @Autowired
    private SalaService salaService;

    @PostMapping("/agregar")
    public ResponseEntity<SalaDTO> agregarSala(@Valid @RequestBody SalaDTO salaDTO) throws Exception {
        ResponseEntity<SalaDTO> response = salaService.agregarSala(salaDTO);
        return new ResponseEntity<>(response.getBody(), HttpStatus.CREATED);
    }

    @GetMapping("/mostrar")
    public ResponseEntity<List<SalaDTO>> listarSalas() throws Exception {
        List<SalaDTO> salas = salaService.listarSala();
        return new ResponseEntity<>(salas, HttpStatus.OK);
    }

    @GetMapping("/mostrar/{id}")
    public ResponseEntity<SalaDTO> buscarSalaPorId(@PathVariable int id) throws Exception {
        ResponseEntity<SalaDTO> response = salaService.buscarPorId(id);
        return new ResponseEntity<>(response.getBody(), HttpStatus.OK);
    }
}
