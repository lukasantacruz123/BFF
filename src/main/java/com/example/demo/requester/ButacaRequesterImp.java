package com.example.demo.requester;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.ButacaDTO;

@Service
public class ButacaRequesterImp implements ButacaRequester {

    @Value("${pathBase}")
    private String urlBase;

    private final RestTemplate restTemplate;

    private final String pathListar = "/butaca/funcion/";
    private final String pathActualizar = "/butaca/actualizar";

    public ButacaRequesterImp(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public List<ButacaDTO> listarButacasPorFuncion(int funcionId) throws Exception {
        String path = urlBase.concat(pathListar).concat(String.valueOf(funcionId));

        ResponseEntity<ButacaDTO[]> response = restTemplate.exchange(
                path, HttpMethod.GET, null, ButacaDTO[].class);

        return Arrays.asList(response.getBody());
    }

    @Override
    public ResponseEntity<ButacaDTO> actualizarButaca(ButacaDTO butaca) throws Exception {
        String path = urlBase.concat(pathActualizar);

        HttpEntity<ButacaDTO> entity = new HttpEntity<>(butaca);
        ResponseEntity<ButacaDTO> response = restTemplate.exchange(
                path, HttpMethod.PUT, entity, ButacaDTO.class);

        return response;
    }
}
