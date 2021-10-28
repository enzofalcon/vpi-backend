package com.VPI.VPI.Dtos;

public class RestaurantesMasVentasDto implements Comparable<RestaurantesMasVentasDto> {

    private String nombreRestaurante;
    private Integer cantidadVentas;

    public String getNombreRestaurante() {
        return nombreRestaurante;
    }

    public void setNombreRestaurante(String nombreRestaurante) {
        this.nombreRestaurante = nombreRestaurante;
    }

    public Integer getCantidadVentas() {
        return cantidadVentas;
    }

    public void setCantidadVentas(Integer cantidadVentas) {
        this.cantidadVentas = cantidadVentas;
    }

    @Override
    public int compareTo(RestaurantesMasVentasDto r) {
        return this.getCantidadVentas().compareTo(r.getCantidadVentas());
    }
}
