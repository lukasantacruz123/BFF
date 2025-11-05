package com.example.demo.service;

import java.util.List;
import com.example.demo.dto.*;

public interface VentaService {
    DetalleDeVentaDTO agregarVenta(VentaDTO dto) throws Exception;
    List<DetalleDeVentaDTO> listarVentasPorUsuario(Long usuarioId) throws Exception;
}
