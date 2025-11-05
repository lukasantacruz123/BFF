package com.example.demo.requester;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.EmailDTO;

@Component
public class EmailRequesterImp implements EmailRequester {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${pathBase}")
    private String emailUrlBase;

    @Override
    public void enviarCorreoConfirmacion(EmailDTO emailDTO) {
        String url = emailUrlBase + "/email/enviar-confirmacion";
        try {
            restTemplate.postForObject(url, emailDTO, String.class);
            System.out.println("✅ Correo reenviado al microservicio de Email");
        } catch (Exception e) {
            System.err.println("⚠️ Error al contactar el microservicio de Email: " + e.getMessage());
        }
    }
}
