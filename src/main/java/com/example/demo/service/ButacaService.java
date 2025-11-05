package com.example.demo.service;

import java.util.List;
import com.example.demo.dto.ButacaDTO;

public interface ButacaService {

    List<ButacaDTO> listarButacasPorFuncion(int funcionId) throws Exception;

    ButacaDTO actualizarEstado(ButacaDTO butaca) throws Exception;
}
