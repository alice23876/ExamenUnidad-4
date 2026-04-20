package com.example.ExamenOrdinario4_Janette.model.usuario;

import com.example.ExamenOrdinario4_Janette.model.prestamo.Prestamo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;
    private String usuarioType; //NOMRAL, ADMIN
    private Boolean activo;

    @OneToMany(mappedBy = "usuario")
    private List<Prestamo> prestamos ;
}
