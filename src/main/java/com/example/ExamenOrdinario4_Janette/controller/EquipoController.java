package com.example.ExamenOrdinario4_Janette.controller;

import com.example.ExamenOrdinario4_Janette.model.equipo.Equipo;
import com.example.ExamenOrdinario4_Janette.repository.EquipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private EquipoRepository equipoRepository;

    @GetMapping
    public List<Equipo> listar() {
        return equipoRepository.findAll();
    }

    @PostMapping
    public Equipo guardar(@RequestBody Equipo equipo) {
        return equipoRepository.save(equipo);
    }
}
