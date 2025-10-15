package br.com.fiap.wire.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "registroconsumo")
public class RegistroConsumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private long id;

    private Date data_hora;
    private Double consumo_kw;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "id_equipamento")
    private Equipamento equipamento;

    // Um registro pode ter vários alertas
    @OneToMany(mappedBy = "registroConsumo", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Alerta> alertas;


}
