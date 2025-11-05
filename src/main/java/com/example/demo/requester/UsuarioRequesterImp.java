package com.example.demo.requester;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class UsuarioRequesterImp {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${pathBase}")
    private String pathBaseUsuario;

    public ResponseEntity<String> login(Map<String, String> request) {
        String url = pathBaseUsuario + "/usuario/login";
        return restTemplate.postForEntity(url, request, String.class);
    }

  
    public ResponseEntity<String> registro(Map<String, Object> request) {
        String url = pathBaseUsuario + "/usuario/registro";
        return restTemplate.postForEntity(url, request, String.class);
    }

   
    public ResponseEntity<String> listarUsuarios(String token) {
        String url = pathBaseUsuario + "/usuario/listar";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
    }
}
