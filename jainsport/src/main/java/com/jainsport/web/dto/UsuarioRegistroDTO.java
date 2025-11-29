package com.jainsport.web.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRegistroDTO {

    private Long id;
    private String nombre;
    private String email;
    private String password;

    // NUEVO → necesarios para solicitudes de maestro
    private Boolean solicitudMaestro;
    private String estadoAprobacion;

    public UsuarioRegistroDTO() {}

    public UsuarioRegistroDTO(Long id, String nombre, String email, String password) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    public UsuarioRegistroDTO(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }
}
