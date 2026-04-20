package com.example.ExamenOrdinario4_Janette.model.equipo;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "equipo")
@Getter
@Setter
@NoArgsConstructor
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String tipoAparato;
    private Boolean disponible;

    @OneToMany(mappedBy = "equipo")
    private List<Equipo> equipos;
}
