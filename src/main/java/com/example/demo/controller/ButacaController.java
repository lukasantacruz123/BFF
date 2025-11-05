package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ButacaDTO;
import com.example.demo.service.ButacaService;

import java.util.List;

@RestController
@RequestMapping("/butaca")
public class ButacaController {

    @Autowired
    private ButacaService butacaService;

    @GetMapping("/funcion/{funcionId}")
    public ResponseEntity<List<ButacaDTO>> obtenerButacasPorFuncion(@PathVariable int funcionId) throws Exception {
        List<ButacaDTO> butacas = butacaService.listarButacasPorFuncion(funcionId);
        return ResponseEntity.ok(butacas);
    }


    @PutMapping("/actualizar")
    public ResponseEntity<ButacaDTO> actualizar(@RequestBody ButacaDTO butaca) throws Exception {
        ButacaDTO actualizada = butacaService.actualizarEstado(butaca);
        return ResponseEntity.ok(actualizada);
    }
}
