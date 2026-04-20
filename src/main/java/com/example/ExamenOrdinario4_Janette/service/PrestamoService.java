package com.example.ExamenOrdinario4_Janette.service;

import com.example.ExamenOrdinario4_Janette.dto.PrestamoDTO;
import com.example.ExamenOrdinario4_Janette.model.equipo.Equipo;
import com.example.ExamenOrdinario4_Janette.model.prestamo.Prestamo;
import com.example.ExamenOrdinario4_Janette.model.usuario.Usuario;
import com.example.ExamenOrdinario4_Janette.repository.EquipoRepository;
import com.example.ExamenOrdinario4_Janette.repository.PrestamoRepository;
import com.example.ExamenOrdinario4_Janette.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Prestamo> findAll(){
        return prestamoRepository.findAll();
    }
    public Prestamo solicitarPrestamo(PrestamoDTO dto){

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId()).orElseThrow();
        Equipo equipo = equipoRepository.findById(dto.getEquipoId()).orElseThrow();

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);
        prestamo.setFechaSolicitud(LocalDate.now());
        boolean usuarioActivo = usuario.getActivo();
        boolean equipoDisponible = equipo.getDisponible();
        long prestamosActivos = prestamoRepository.countByUsuarioAndEstadoIn(
                usuario,
                List.of("SOLICITADO", "APROBADO")
        );

        if(!usuarioActivo || !equipoDisponible || prestamosActivos >= 2){
            prestamo.setEstado("RECHAZADO");
        }else{
            prestamo.setEstado("SOLICITADO");
        }

        return prestamoRepository.save(prestamo);
    }
    public Prestamo aprobarPrestamo(Integer idPrestamo){

        Prestamo prestamo = prestamoRepository.findById(idPrestamo).orElseThrow();

        if(!prestamo.getEstado().equals("SOLICITADO")){
            throw new RuntimeException("solo se pueden aprobar en estado solicitado");
        }

        prestamo.setEstado("APROBADO");

        Equipo equipo = prestamo.getEquipo();
        equipo.setDisponible(false);
        equipoRepository.save(equipo);

        return prestamoRepository.save(prestamo);
    }

    public Prestamo registrarDevolucion(Integer idPrestamo){

        Prestamo prestamo = prestamoRepository.findById(idPrestamo).orElseThrow();

        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucion(LocalDate.now());

        Equipo equipo = prestamo.getEquipo();
        equipo.setDisponible(true);
        equipoRepository.save(equipo);

        return prestamoRepository.save(prestamo);
    }
    public Prestamo rechazarPrestamo(Integer idPrestamo){

        Prestamo prestamo = prestamoRepository.findById(idPrestamo).orElseThrow();

        if(!prestamo.getEstado().equals("SOLICITADO")){
            throw new RuntimeException("solo se puede rechazar si esta solicitado");
        }

        prestamo.setEstado("RECHAZADO");

        return prestamoRepository.save(prestamo);
    }
    public List<Equipo> buscarEquipoDisponiblePorNombre(String nombre){
        return equipoRepository.findByNombreContainingAndDisponibleTrue(nombre);
    }
}
