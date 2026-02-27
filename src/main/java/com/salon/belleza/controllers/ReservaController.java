package com.salon.belleza.controllers;

import com.salon.belleza.domain.Reserva;
import com.salon.belleza.service.ReservaService;
import com.salon.belleza.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("reservas")
public class ReservaController {

    private final ReservaService reservaService;
    private final ServicioService servicioService;

    public ReservaController(ReservaService reservaService, ServicioService servicioService) {
        this.reservaService = reservaService;
        this.servicioService = servicioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("reservas", reservaService.listar());
        return "reserva/lista";
    }

    @GetMapping("nueva")
    public String nueva(Model model) {
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("servicios", servicioService.listar());
        model.addAttribute("titulo", "Nueva reserva");
        return "reserva/formulario";
    }

    @GetMapping("editar")
    public String editar(@PathVariable Long id, Model model) {
        Reserva reserva = reservaService.obtenerPorId(id);
        if (reserva == null) {
            return "redirect:/reservas";
        }
        model.addAttribute("reserva", reserva);
        model.addAttribute("servicios", servicioService.listar());
        model.addAttribute("titulo", "Editar reserva");
        return "reserva/formulario";
    }

    @PostMapping("guardar")
    public String guardar(@ModelAttribute Reserva reserva) {
        reservaService.guardar(reserva);
        return "redirect:/reservas";
    }

    @GetMapping("eliminar")
    public String eliminar(@PathVariable Long id) {
        reservaService.eliminar(id);
        return "redirect:/reservas";
    }
}
