package com.example.ExamenOrdinario4_Janette.model.prestamo;
import com.example.ExamenOrdinario4_Janette.model.equipo.Equipo;
import com.example.ExamenOrdinario4_Janette.model.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "prestamo")
@Getter
@Setter
@NoArgsConstructor

public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String estado; // (SOLICITADO, APROBADO, RECHAZADO, DEVUELTO)
    private LocalDate fechaSolicitud;
    private LocalDate fechaDevolucion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

}

// id
//fechaSolicitud
//fechaDevolucion
//usuario (ManyToOne)
//equipo (ManyToOne)
//estado (SOLICITADO, APROBADO, RECHAZADO, DEVUELTO)
