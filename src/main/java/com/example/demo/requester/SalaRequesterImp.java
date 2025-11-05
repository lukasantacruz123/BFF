package com.example.demo.requester;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.SalaDTO;

@Service
public class SalaRequesterImp implements SalaRequester {

    @Value("${pathBase}")
    private String urlBase;

    private final String pathAgregar = "/sala/agregar";
    private final String pathListar = "/sala/mostrar";
    private final String pathBuscar = "/sala/mostrar/";

    private final RestTemplate restTemplate;

    public SalaRequesterImp(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public ResponseEntity<SalaDTO> agregarSala(SalaDTO salaDTO) throws Exception {
        HttpEntity<SalaDTO> entity = new HttpEntity<>(salaDTO);
        String path = urlBase.concat(pathAgregar);

        ResponseEntity<SalaDTO> response = restTemplate.exchange(
                path, HttpMethod.POST, entity, SalaDTO.class);

        return response;
    }

    @Override
    public List<SalaDTO> listarSala() throws Exception {
        String path = urlBase.concat(pathListar);

        ResponseEntity<SalaDTO[]> response = restTemplate.exchange(
                path, HttpMethod.GET, null, SalaDTO[].class);

        return Arrays.asList(response.getBody());
    }

    @Override
    public ResponseEntity<SalaDTO> buscarPorId(int id) throws Exception {
        String path = urlBase.concat(pathBuscar).concat(String.valueOf(id));

        ResponseEntity<SalaDTO> response = restTemplate.exchange(
                path, HttpMethod.GET, null, SalaDTO.class);

        return response;
    }
}
