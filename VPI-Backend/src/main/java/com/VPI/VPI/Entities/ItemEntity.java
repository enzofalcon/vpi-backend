package com.VPI.VPI.Entities;

import javax.persistence.*;

@Entity
@Table(name="Items")
public class ItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idItem;
    private Integer cantidad;
    private Double precio;

    public ItemEntity() {
    }

    public ItemEntity(Integer idItem, Integer cantidad, Double precio) {
        this.idItem = idItem;
        this.cantidad = cantidad;
        this.precio = precio;

    }

    public Integer getIdItem() {
        return idItem;
    }

    public void setIdItem(Integer idItem) {
        this.idItem = idItem;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }



    /*Relaciones*/

    @ManyToOne
    @JoinColumn(name = "idPedido",referencedColumnName = "idPedido")
    private PedidoEntity pedido;

}
