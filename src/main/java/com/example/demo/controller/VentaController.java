package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.*;
import com.example.demo.service.VentaService;

@RestController
@RequestMapping("/venta")
@CrossOrigin(origins = "http://localhost:4200")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @PostMapping("/agregar")
    public ResponseEntity<DetalleDeVentaDTO> agregarVenta(@RequestBody VentaDTO dto) throws Exception {
        DetalleDeVentaDTO respuesta = ventaService.agregarVenta(dto);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<DetalleDeVentaDTO>> listarVentas(@PathVariable Long usuarioId) throws Exception {
        List<DetalleDeVentaDTO> ventas = ventaService.listarVentasPorUsuario(usuarioId);
        return new ResponseEntity<>(ventas, HttpStatus.OK);
    }
}
