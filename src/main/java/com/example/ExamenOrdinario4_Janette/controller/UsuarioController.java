package com.example.ExamenOrdinario4_Janette.controller;

import com.example.ExamenOrdinario4_Janette.model.usuario.Usuario;
import com.example.ExamenOrdinario4_Janette.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipo")
public class UsuarioController {
    @GetMapping
    public List<Usuario> listar(){
        return UsuarioRepository.findAll();
    }

    @PostMapping
    public Usuario guardar(@RequestBody Usuario usuario){
        return UsuarioRepository.save(usuario);
    }
}

