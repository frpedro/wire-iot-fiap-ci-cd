package br.com.fiap.wire.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "equipamento")
public class Equipamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipamento")
    private long id;

    private String nome;
    private String tipo;
    private Double consumo_medio_kw;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "id_setor")
    private Setor setor;

    // Um equipamento tem vários sensores
    @OneToMany(mappedBy = "equipamento", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<SensorIOT> sensores;

    // Um equipamento pode ter vários registros de consumo
    @OneToMany(mappedBy = "equipamento", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<RegistroConsumo> registros;

}
