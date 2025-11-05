package com.example.demo.requester;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.demo.dto.*;

@Service
public class VentaRequesterImp implements VentaRequester {

    @Value("${pathBase}")
    private String urlBase;

    private final RestTemplate restTemplate;

    private final String pathAgregar = "/venta/agregar";
    private final String pathPorUsuario = "/venta/usuario/";

    public VentaRequesterImp(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public ResponseEntity<DetalleDeVentaDTO> agregarVenta(VentaDTO dto) throws Exception {
        HttpEntity<VentaDTO> entity = new HttpEntity<>(dto);
        String path = urlBase.concat(pathAgregar);

        ResponseEntity<DetalleDeVentaDTO> response = restTemplate.exchange(
                path, HttpMethod.POST, entity, DetalleDeVentaDTO.class);

        return response;
    }

    @Override
    public List<DetalleDeVentaDTO> listarVentasPorUsuario(Long usuarioId) throws Exception {
        String path = urlBase.concat(pathPorUsuario).concat(usuarioId.toString());

        ResponseEntity<DetalleDeVentaDTO[]> response = restTemplate.exchange(
                path, HttpMethod.GET, null, DetalleDeVentaDTO[].class);

        return Arrays.asList(response.getBody());
    }
}
