package com.example.lab7_20221203.controller;

import com.example.lab7_20221203.entity.Trabajador;
import com.example.lab7_20221203.repository.TrabajadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/trabajadores")
public class TrabajadorController {

    final TrabajadorRepository trabajadorRepository;

    public TrabajadorController(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    @GetMapping
    public String vistaTrabajadores(Model model) {

        List<Trabajador> trabajadores = trabajadorRepository.findAll();
        model.addAttribute("trabajadores", trabajadores);

        return "trabajadores";
    }

}
