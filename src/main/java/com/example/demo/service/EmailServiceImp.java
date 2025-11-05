package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmailDTO;
import com.example.demo.requester.EmailRequester;

@Service
public class EmailServiceImp implements EmailService {

    @Autowired
    private EmailRequester emailRequester;

    @Override
    public void enviarCorreoConfirmacion(EmailDTO emailDTO) {
        emailRequester.enviarCorreoConfirmacion(emailDTO);
    }
}
