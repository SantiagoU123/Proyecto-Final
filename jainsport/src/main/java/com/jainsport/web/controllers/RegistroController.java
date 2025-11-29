package com.jainsport.web.controllers;

import com.jainsport.web.dto.UsuarioRegistroDTO;
import com.jainsport.web.service.UsuarioService;
import com.jainsport.web.service.ValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@RequestMapping("/registro")
@Tag(name = "RegistroController", description = "Controlador para manejar el registro de nuevos usuarios.")
public class RegistroController {

    private final UsuarioService usuarioService;
    
    @Autowired
    private ValidationService validationService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @ModelAttribute("usuario")
    public UsuarioRegistroDTO retornarNuevoUsuarioRegistroDTO() {
        return new UsuarioRegistroDTO();
    }

    @Operation(summary = "Mostrar formulario de registro de usuario")
    @GetMapping
    public String mostrarFormularioDeRegistro() {
        return "registro";
    }

    @Operation(summary = "Registrar una nueva cuenta de usuario")
    @PostMapping
    public String registrarCuentaDeUsuario(
            @ModelAttribute("usuario") UsuarioRegistroDTO registroDTO,
            @RequestParam(value = "esMaestro", required = false) Boolean esMaestro,
            RedirectAttributes redirectAttributes) {
        
        // Validar si el correo ya existe
        if (validationService.existeCorreo(registroDTO.getEmail())) {
            redirectAttributes.addFlashAttribute("errorCorreo", "¡Este correo ya está registrado!");
            redirectAttributes.addFlashAttribute("usuario", registroDTO);
            return "redirect:/registro";
        }
        
        // Validar si el nombre ya existe
        if (validationService.existeNombre(registroDTO.getNombre())) {
            redirectAttributes.addFlashAttribute("errorNombre", "¡Este nombre ya está registrado!");
            redirectAttributes.addFlashAttribute("usuario", registroDTO);
            return "redirect:/registro";
        }

        boolean solicitudMaestro = esMaestro != null && esMaestro;
        
        try {
            usuarioService.save(registroDTO, solicitudMaestro);
            
            if (solicitudMaestro) {
                redirectAttributes.addFlashAttribute("exitoMaestro", 
                    "¡Solicitud enviada! Un administrador revisará tu petición para ser maestro.");
            }
            
            return "redirect:/registro?exito=true";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Ocurrió un error durante el registro. Intenta de nuevo.");
            return "redirect:/registro";
        }
    }
}