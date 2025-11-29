package com.jainsport.web.controllers;

import com.jainsport.web.model.Clase;
import com.jainsport.web.model.Usuario;
import com.jainsport.web.service.ClaseService;
import com.jainsport.web.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.security.Principal;
import java.util.Collection;
import java.util.List;

@Controller
@Tag(name = "MainController", description = "Controlador principal para manejar las solicitudes de la aplicación web.")
public class MainController {

    @Autowired
    private UsuarioService servicio;

    @Autowired
    private ClaseService claseService;

    @Operation(summary = "Mostrar página de inicio de sesión")
    @GetMapping("/login")
    public String IniciarSesion() {
        return "login";
    }

    @Operation(summary = "Mostrar página principal")
    @GetMapping("/")
    public String Inicio() {
        return "index";
    }

    @Operation(summary = "Mostrar página de inicio")
    @GetMapping("/inicio")
    public String Index() {
        return "index";
    }

    @Operation(summary = "Mostrar página sobre nosotros")
    @GetMapping("/sobre_nosotros")
    public String Sobre_nosotros() {
        return "sobre_nosotros";
    }

    @Operation(summary = "Mostrar página de contacto")
    @GetMapping("/contacto")
    public String Contacto() {
        return "contacto";
    }

    @Operation(summary = "Mostrar página de inicio del usuario")
    @GetMapping("/home")
    public String metodohome(Model model, Principal principal) {

        boolean isAdmin = false;
        boolean isMaestro = false;
        String username = null;

        if (principal != null) {
            username = principal.getName();
            model.addAttribute("username", username);

            if (principal instanceof Authentication) {
                Collection<? extends GrantedAuthority> authorities =
                        ((Authentication) principal).getAuthorities();

                isAdmin = authorities.stream().anyMatch(r -> r.getAuthority().equals("ROLE_ADMIN"));
                isMaestro = authorities.stream().anyMatch(r -> r.getAuthority().equals("ROLE_MAESTRO"));
            }
        }

        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("isMaestro", isMaestro);

        List<Clase> clases = claseService.obtenerTodasLasClases();
        model.addAttribute("clases", clases);

        if (isAdmin) {
            List<Usuario> solicitudesPendientes = servicio.obtenerSolicitudesPendientes();
            model.addAttribute("solicitudesPendientes", solicitudesPendientes);
        } else {
            model.addAttribute("solicitudesPendientes", List.of());
        }

        return "home";
    }

    @Secured("ROLE_ADMIN")
    @GetMapping("/adminmenu")
    @Operation(summary = "Mostrar el menú del administrador")
    public String adminmenu(Model model, Principal principal) {

        String username = principal != null ? principal.getName() : null;
        model.addAttribute("username", username);

        boolean isAdmin = false;

        if (principal instanceof Authentication) {
            Collection<? extends GrantedAuthority> authorities =
                    ((Authentication) principal).getAuthorities();

            isAdmin = authorities.stream().anyMatch(role -> role.getAuthority().equals("ROLE_ADMIN"));
        }

        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("isMaestro", false);
        model.addAttribute("usuarios", servicio.listarUsuarios());

        return "adminmenu";
    }

    @GetMapping("/edit/{id}")
    @Operation(summary = "Editar un usuario por ID")
    public String editarUsuario(@PathVariable Long id, Model model) {
        Usuario usuario = servicio.obtenerUsuarioPorId(id);
        model.addAttribute("usuario", usuario);
        return "edit";
    }

    @PostMapping("/actualizarUsuario")
    @Operation(summary = "Actualizar datos de un usuario")
    public String actualizarUsuario(@ModelAttribute Usuario usuario) {
        servicio.actualizarUsuario(usuario);
        return "redirect:/adminmenu";
    }

    @PostMapping("/eliminarUsuario/{id}")
    @Operation(summary = "Eliminar un usuario por ID")
    public String eliminarUsuario(@PathVariable Long id) {
        servicio.eliminarUsuario(id);
        return "redirect:/adminmenu?exito=true";
    }
}



