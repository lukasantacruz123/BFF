package com.example.demo.requester;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.FuncionDTO;
import com.example.demo.dto.FuncionDiaDTO;

@Service
public class FuncionRequesterImp implements FuncionRequester {

    @Value("${pathBase}")
    private String urlBase;

    private final RestTemplate restTemplate;

    private final String pathAgregar = "/funcion/agregar";
    private final String pathListar = "/funcion/mostrar";
    private final String pathEliminar = "/funcion/eliminar/";
    private final String pathPorId = "/funcion/";
    private final String pathPorPelicula = "/funcion/pelicula/";

    public FuncionRequesterImp(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public ResponseEntity<FuncionDTO> agregarFuncion(FuncionDTO funcionDTO) throws Exception {
        HttpEntity<FuncionDTO> entity = new HttpEntity<>(funcionDTO);
        String path = urlBase.concat(pathAgregar);

        return restTemplate.exchange(path, HttpMethod.POST, entity, FuncionDTO.class);
    }

    @Override
    public List<FuncionDTO> listarFuncion() throws Exception {
        String path = urlBase.concat(pathListar);

        ResponseEntity<FuncionDTO[]> response = restTemplate.exchange(
                path, HttpMethod.GET, null, FuncionDTO[].class);

        return Arrays.asList(response.getBody());
    }

    @Override
    public ResponseEntity<Void> eliminarFuncion(int id) throws Exception {
        String path = urlBase.concat(pathEliminar).concat(String.valueOf(id));

        return restTemplate.exchange(path, HttpMethod.DELETE, null, Void.class);
    }

    @Override
    public ResponseEntity<FuncionDTO> obtenerPorId(int id) throws Exception {
        String path = urlBase.concat(pathPorId).concat(String.valueOf(id));

        return restTemplate.exchange(path, HttpMethod.GET, null, FuncionDTO.class);
    }

    @Override
    public ResponseEntity<List<FuncionDiaDTO>> obtenerPorPeliculaId(int peliculaId) throws Exception {
        String path = urlBase.concat(pathPorPelicula).concat(String.valueOf(peliculaId));

        ResponseEntity<FuncionDiaDTO[]> response = restTemplate.exchange(
                path, HttpMethod.GET, null, FuncionDiaDTO[].class);

        return ResponseEntity.ok(Arrays.asList(response.getBody()));
    }
}
