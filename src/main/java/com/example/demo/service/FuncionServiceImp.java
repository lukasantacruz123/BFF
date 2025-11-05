package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.FuncionDTO;
import com.example.demo.dto.FuncionDiaDTO;
import com.example.demo.requester.FuncionRequester;

@Service
public class FuncionServiceImp implements FuncionService {

    @Autowired
    private FuncionRequester funcionRequester;

    @Override
    public ResponseEntity<FuncionDTO> agregarFuncion(FuncionDTO funcionDTO) throws Exception {
        return funcionRequester.agregarFuncion(funcionDTO);
    }

    @Override
    public List<FuncionDTO> listarFuncion() throws Exception {
        return funcionRequester.listarFuncion();
    }

    @Override
    public ResponseEntity<Void> eliminarFuncion(int id) throws Exception {
        return funcionRequester.eliminarFuncion(id);
    }

    @Override
    public ResponseEntity<FuncionDTO> obtenerPorId(int id) throws Exception {
        return funcionRequester.obtenerPorId(id);
    }

    @Override
    public ResponseEntity<List<FuncionDiaDTO>> obtenerPorPeliculaId(int peliculaId) throws Exception {
        return funcionRequester.obtenerPorPeliculaId(peliculaId);
    }
}
