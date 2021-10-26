package com.VPI.VPI.Dtos;

public class RestMenuDto {

    private String IdRestaurante;
    private Integer idMenu;


    public String getIdRestaurante() {
        return IdRestaurante;
    }

    public void setIdRestaurante(String idRestaurante) {
        IdRestaurante = idRestaurante;
    }

    public Integer getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(Integer idMenu) {
        this.idMenu = idMenu;
    }
}
