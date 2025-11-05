package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.FuncionDTO;
import com.example.demo.dto.FuncionDiaDTO;
import com.example.demo.service.FuncionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bff/funcion")
public class FuncionController {

    @Autowired
    private FuncionService funcionService;

    // Agregar función
    @PostMapping("/agregar")
    public ResponseEntity<FuncionDTO> agregarFuncion(@Valid @RequestBody FuncionDTO funcionDTO) throws Exception {
        return funcionService.agregarFuncion(funcionDTO);
    }

    // Listar todas
    @GetMapping("/mostrar")
    public ResponseEntity<List<FuncionDTO>> listarFunciones() throws Exception {
        List<FuncionDTO> funciones = funcionService.listarFuncion();
        return ResponseEntity.ok(funciones);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<FuncionDTO> obtenerFuncionPorId(@PathVariable int id) throws Exception {
        return funcionService.obtenerPorId(id);
    }

    // Buscar por Película
    @GetMapping("/pelicula/{peliculaId}")
    public ResponseEntity<List<FuncionDiaDTO>> obtenerFuncionesPorPelicula(@PathVariable int peliculaId) throws Exception {
        return funcionService.obtenerPorPeliculaId(peliculaId);
    }

    // Eliminar función
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarFuncion(@PathVariable int id) throws Exception {
        return funcionService.eliminarFuncion(id);
    }
}
