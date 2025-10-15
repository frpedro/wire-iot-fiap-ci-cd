package br.com.fiap.wire.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "setor")
public class Setor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_setor")
    private long id;

    private String responsavel;

    @Column(name = "nome_setor")
    private String nome;

    @OneToMany(mappedBy = "setor", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Equipamento> equipamentos;

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

}
