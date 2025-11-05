package com.example.demo.requester;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.example.demo.dto.VentaDTO;
import com.example.demo.dto.DetalleDeVentaDTO;

public interface VentaRequester {
    ResponseEntity<DetalleDeVentaDTO> agregarVenta(VentaDTO dto) throws Exception;
    List<DetalleDeVentaDTO> listarVentasPorUsuario(Long usuarioId) throws Exception;
}
