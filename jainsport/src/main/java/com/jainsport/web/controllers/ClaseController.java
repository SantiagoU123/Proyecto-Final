package com.jainsport.web.controllers;

import com.jainsport.web.model.Clase;
import com.jainsport.web.service.ClaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clases")
public class ClaseController {

    @Autowired
    private ClaseService claseService;

    /** SOLO ADMIN y MAESTRO pueden AGREGAR */
    @PreAuthorize("hasAnyRole('ADMIN', 'MAESTRO')")
    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("clase", new Clase());
        model.addAttribute("accion", "Agregar");
        return "clase-form";
    }

    /** SOLO ADMIN y MAESTRO pueden GUARDAR */
    @PreAuthorize("hasAnyRole('ADMIN', 'MAESTRO')")
    @PostMapping("/guardar")
    public String guardarClase(@ModelAttribute Clase clase, RedirectAttributes redirectAttributes) {
        claseService.guardarClase(clase);
        redirectAttributes.addFlashAttribute("mensaje", "Clase guardada exitosamente");
        return "redirect:/home";
    }

    /** SOLO ADMIN y MAESTRO pueden EDITAR */
    @PreAuthorize("hasAnyRole('ADMIN', 'MAESTRO')")
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Clase clase = claseService.obtenerClasePorId(id);
        model.addAttribute("clase", clase);
        model.addAttribute("accion", "Editar");
        return "clase-form";
    }

    /** SOLO ADMIN y MAESTRO pueden ELIMINAR */
    @PreAuthorize("hasAnyRole('ADMIN', 'MAESTRO')")
    @PostMapping("/eliminar/{id}")
    public String eliminarClase(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        claseService.eliminarClase(id);
        redirectAttributes.addFlashAttribute("mensaje", "Clase eliminada exitosamente");
        return "redirect:/home";
    }
}