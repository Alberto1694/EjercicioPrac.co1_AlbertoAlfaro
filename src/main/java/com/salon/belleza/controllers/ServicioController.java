package com.salon.belleza.controllers;

import com.salon.belleza.domain.Servicio;
import com.salon.belleza.service.CategoriaService;
import com.salon.belleza.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("servicios")
public class ServicioController {

    private final ServicioService servicioService;
    private final CategoriaService categoriaService;

    public ServicioController(ServicioService servicioService, CategoriaService categoriaService) {
        this.servicioService = servicioService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("servicios", servicioService.listar());
        return "servicio/lista";
    }

    @GetMapping("nuevo")
    public String nuevo(Model model) {
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("titulo", "Nuevo servicio");
        return "servicio/formulario";
    }

    @GetMapping("editar")
    public String editar(@PathVariable Long id, Model model) {
        Servicio servicio = servicioService.obtenerPorId(id);
        if (servicio == null) {
            return "redirect:/servicios";
        }
        model.addAttribute("servicio", servicio);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("titulo", "Editar servicio");
        return "servicio/formulario";
    }

    @PostMapping("guardar")
    public String guardar(@ModelAttribute Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/servicios";
    }

    @GetMapping("eliminar")
    public String eliminar(@PathVariable Long id) {
        servicioService.eliminar(id);
        return "redirect:/servicios";
    }
}
