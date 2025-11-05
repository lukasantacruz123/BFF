package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.example.demo.dto.*;
import com.example.demo.requester.VentaRequester;

@Service
public class VentaServiceImp implements VentaService {

    @Autowired
    private VentaRequester ventaRequester;

    @Override
    public DetalleDeVentaDTO agregarVenta(VentaDTO dto) throws Exception {
        ResponseEntity<DetalleDeVentaDTO> response = ventaRequester.agregarVenta(dto);
        return response.getBody();
    }

    @Override
    public List<DetalleDeVentaDTO> listarVentasPorUsuario(Long usuarioId) throws Exception {
        return ventaRequester.listarVentasPorUsuario(usuarioId);
    }
}
