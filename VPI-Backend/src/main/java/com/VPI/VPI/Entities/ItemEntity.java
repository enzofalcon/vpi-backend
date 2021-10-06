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

    public ItemEntity(Integer idItem, Integer cantidad, Double precio, MenuEntity menu) {
        this.idItem = idItem;
        this.cantidad = cantidad;
        this.precio = precio;
        this.menu = menu;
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

    public MenuEntity getMenu() {
        return menu;
    }

    public void setMenu(MenuEntity menu) {
        this.menu = menu;
    }

    /*Relaciones*/
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "idMenu",referencedColumnName = "idMenu")
    private MenuEntity menu;

    @ManyToOne
    @JoinColumn(name = "idPedido",referencedColumnName = "idPedido")
    private PedidoEntity pedido;

}
