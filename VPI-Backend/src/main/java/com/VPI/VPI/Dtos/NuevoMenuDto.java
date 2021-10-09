package com.VPI.VPI.Dtos;

import javax.validation.constraints.NotBlank;

public class NuevoMenuDto {
    @NotBlank
    private String Restaurante_id;
    @NotBlank
    private String nombre;
    private String categoria;
    private Boolean promocion;
    private String descripcion;
    @NotBlank
    private Double costo;
    private Double descuento;
    private String imagen;

    public String getRestaurante() {
        return Restaurante_id;
    }

    public void setRestaurante(String Restaurante_id) {
        this.Restaurante_id = Restaurante_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean getPromocion() {
        return promocion;
    }

    public void setPromocion(Boolean promocion) {
        this.promocion = promocion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
