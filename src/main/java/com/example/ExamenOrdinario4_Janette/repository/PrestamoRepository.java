package com.example.ExamenOrdinario4_Janette.repository;

import com.example.ExamenOrdinario4_Janette.model.prestamo.Prestamo;
import com.example.prestamo.model.Prestamo;
import com.example.prestamo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

    long countByUsuarioAndEstadoIn(Usuario usuario, List<String> estados);

}
