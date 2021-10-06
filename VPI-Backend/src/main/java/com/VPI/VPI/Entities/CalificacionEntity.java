package com.VPI.VPI.Entities;

import javax.persistence.*;

@Entity
@Table(name = "calificaciones")
public class CalificacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Double puntuacion;
    private boolean isCliente;

    public CalificacionEntity() {
    }

    public CalificacionEntity(Integer id, Double puntuacion, boolean isCliente, ClienteEntity cliente, RestauranteEntity restaurante) {
        this.id = id;
        this.puntuacion = puntuacion;
        this.isCliente = isCliente;
        this.cliente = cliente;
        this.restaurante = restaurante;
    }

    @Column(name = "id", nullable = false)
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}

    @Column(name = "puntuacion", nullable = false)
    public Double getPuntuacion() {return puntuacion;}
    public void setPuntuacion(Double puntuacion) {this.puntuacion = puntuacion;}

    @Column(name = "isCliente", nullable = false)
    public boolean isCliente() {return isCliente;}
    public void setCliente(boolean cliente) {isCliente = cliente;}

    @Column(name = "cliente")
    public ClienteEntity getCliente() {return cliente;}
    public void setCliente(ClienteEntity cliente) {this.cliente = cliente;    }


    @Column(name = "restaurante")
    public RestauranteEntity getRestaurante() {return restaurante;}
    public void setRestaurante(RestauranteEntity restaurante) {this.restaurante = restaurante;}

    /*Relaciones*/
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cliente_id", referencedColumnName = "email")
    private ClienteEntity cliente;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Restaurante_id", referencedColumnName = "email")
    private RestauranteEntity restaurante;

}

