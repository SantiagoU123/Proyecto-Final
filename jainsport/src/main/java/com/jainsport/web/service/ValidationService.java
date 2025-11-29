package com.jainsport.web.service;

import com.jainsport.web.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public boolean existeCorreo(String email) {
        return usuarioRepository.findByEmail(email) != null;
    }

    public boolean existeNombre(String nombre) {
        return usuarioRepository.findByNombre(nombre) != null;
    }
}