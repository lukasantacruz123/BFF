package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ButacaDTO;
import com.example.demo.requester.ButacaRequester;

import java.util.List;

@Service
public class ButacaServiceImp implements ButacaService {

    @Autowired
    private ButacaRequester butacaRequester;

    @Override
    public List<ButacaDTO> listarButacasPorFuncion(int funcionId) throws Exception {
        return butacaRequester.listarButacasPorFuncion(funcionId);
    }

    @Override
    public ButacaDTO actualizarEstado(ButacaDTO butaca) throws Exception {
        return butacaRequester.actualizarButaca(butaca).getBody();
    }
}
