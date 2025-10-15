package br.com.fiap.wire.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name = "alerta")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alerta")
    private long id;

    private String tipo_alerta;
    private String descricao;
    private Date data_hora;

    @ManyToOne
    @JoinColumn(name = "id_registro")
    private RegistroConsumo registroConsumo;


}
