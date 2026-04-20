package com.example.ExamenOrdinario4_Janette.repository;

import com.example.ExamenOrdinario4_Janette.model.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
