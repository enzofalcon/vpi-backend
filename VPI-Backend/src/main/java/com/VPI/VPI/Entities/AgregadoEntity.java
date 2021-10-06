package com.VPI.VPI.Entities;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="Agregados")
public class AgregadoEntity {
    @Id
    private String nombre;
    private Double costo;

    public AgregadoEntity() {
    }

    public AgregadoEntity(String nombre, Double costo, Set<MenuEntity> menu) {
        this.nombre = nombre;
        this.costo = costo;
        this.menu = menu;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public Set<MenuEntity> getMenu() {
        return menu;
    }

    public void setMenu(Set<MenuEntity> menu) {
        this.menu = menu;
    }

    /*Relaciones*/
    @ManyToMany(cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    @JoinTable(
            name = "menu_agregados",
            joinColumns = { @JoinColumn(name = "agregado_id") },
            inverseJoinColumns = { @JoinColumn(name = "menu_id") })
    private Set<MenuEntity> menu = new HashSet<>();
}
