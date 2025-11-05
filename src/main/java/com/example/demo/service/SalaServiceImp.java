package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SalaDTO;
import com.example.demo.requester.SalaRequester;

@Service
public class SalaServiceImp implements SalaService {

    @Autowired
    private SalaRequester salaRequester;

    @Override
    public ResponseEntity<SalaDTO> agregarSala(SalaDTO salaDTO) throws Exception {
        return salaRequester.agregarSala(salaDTO);
    }

    @Override
    public List<SalaDTO> listarSala() throws Exception {
        return salaRequester.listarSala();
    }

    @Override
    public ResponseEntity<SalaDTO> buscarPorId(int id) throws Exception {
        return salaRequester.buscarPorId(id);
    }
}
