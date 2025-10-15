package br.com.fiap.wire.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "sensoriot")
public class SensorIOT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sensor")
    private long id;

    private String tipo_sensor;
    private String status;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "id_equipamento")
    private Equipamento equipamento;
}
