package com.example.ExamenOrdinario4_Janette.controller;

import com.example.ExamenOrdinario4_Janette.dto.PrestamoDTO;
import com.example.ExamenOrdinario4_Janette.model.prestamo.Prestamo;
import com.example.ExamenOrdinario4_Janette.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {
    @Autowired
    private PrestamoService prestamoService;

    @PostMapping("/solicitar")
    public Prestamo solicitar(@RequestBody PrestamoDTO dto){
        return prestamoService.solicitarPrestamo(dto);
    }

    @PutMapping("/aprobar/{id}")
    public Prestamo aprobar(@PathVariable Integer id){
        return prestamoService.aprobarPrestamo(id);
    }

    @PutMapping("/devolver/{id}")
    public Prestamo devolver(@PathVariable Integer id){
        return prestamoService.registrarDevolucion(id);
    }

    @PutMapping("/rechazar/{id}")
    public Prestamo rechazar(@PathVariable Integer id){
        return prestamoService.rechazarPrestamo(id);
    }
    @GetMapping
    public List<Prestamo> listar(){
        return prestamoService.findAll();
    }
}
