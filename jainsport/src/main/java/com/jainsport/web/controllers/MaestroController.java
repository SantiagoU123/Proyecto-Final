package com.jainsport.web.controllers;

import com.jainsport.web.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/maestro")
public class MaestroController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Aprobar solicitud de maestro
     */
    @Secured("ROLE_ADMIN")
    @GetMapping("/aprobar/{id}")
    public String aprobarMaestro(@PathVariable("id") Long id) {
        usuarioService.aprobarMaestro(id);
        return "redirect:/home?solicitudAprobada=true";
    }

    /**
     * Rechazar solicitud de maestro
     */
    @Secured("ROLE_ADMIN")
    @GetMapping("/rechazar/{id}")
    public String rechazarMaestro(@PathVariable("id") Long id) {
        usuarioService.rechazarMaestro(id);
        return "redirect:/home?solicitudRechazada=true";
    }
}
