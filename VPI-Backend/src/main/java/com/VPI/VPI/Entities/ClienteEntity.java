package com.VPI.VPI.Entities;


import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "clientes")
public class ClienteEntity extends UsuarioEntity{

    private String nombre;
    private String apellido;
    private Boolean bloqueado;
    private String celular;
    private String foto;

    public ClienteEntity() {
    }

    public ClienteEntity(String nombre, String apellido, Boolean bloqueado, String celular, String foto, Set<RestauranteEntity> restaurantes, CalificacionEntity calificacion, Set<PedidoEntity> pedido, Set<DireccionEntity> direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.bloqueado = bloqueado;
        this.celular = celular;
        this.foto = foto;
        this.restaurantes = restaurantes;
        this.calificacion = calificacion;
        this.pedido = pedido;
        this.direccion = direccion;
    }

    @Column(name = "nombre", nullable = false)
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    @Column(name = "apellido", nullable = false)
    public String getApellido() {return apellido;}
    public void setApellido(String apellido) {this.apellido = apellido;}

    @Column(name = "bloqueado", nullable = false)
    public Boolean getBloqueado() {return bloqueado;}
    public void setBloqueado(Boolean bloqueado) {this.bloqueado = bloqueado;}

    @Column(name = "celular", nullable = false)
    public String getCelular() {return celular;}
    public void setCelular(String celular) {this.celular = celular;}

    @Column(name = "foto", nullable = false)
    public String getFoto() {
        return foto;
    }
    public void setFoto(String foto) {
        this.foto = foto;
    }

    public Set<RestauranteEntity> getRestaurantes() {
        return restaurantes;
    }

    public void setRestaurantes(Set<RestauranteEntity> restaurantes) {
        this.restaurantes = restaurantes;
    }

    public CalificacionEntity getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(CalificacionEntity calificacion) {
        this.calificacion = calificacion;
    }

    public Set<PedidoEntity> getPedido() {
        return pedido;
    }

    public void setPedido(Set<PedidoEntity> pedido) {
        this.pedido = pedido;
    }

    public Set<DireccionEntity> getDireccion() {
        return direccion;
    }

    public void setDireccion(Set<DireccionEntity> direccion) {
        this.direccion = direccion;
    }

    /*Relaciones*/
    @ManyToMany(cascade = {
            CascadeType.PERSIST,
            CascadeType.MERGE
    })
    @JoinTable(
            name = "favoritos",
            joinColumns = { @JoinColumn(name = "cliente_id") },
            inverseJoinColumns = { @JoinColumn(name = "Restaurante_id") })
    private Set<RestauranteEntity> restaurantes = new HashSet<>();

    @OneToOne(mappedBy = "cliente")
    private CalificacionEntity calificacion;

    @OneToMany(mappedBy = "cliente")
    private Set<PedidoEntity> pedido;

    @OneToMany(mappedBy = "cliente")
    private Set<DireccionEntity> direccion;
}
