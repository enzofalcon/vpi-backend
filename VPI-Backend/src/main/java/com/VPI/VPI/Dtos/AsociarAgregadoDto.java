package com.VPI.VPI.Dtos;

import java.util.List;

public class AsociarAgregadoDto {

    private Integer IdMenu;
    private List<Integer> IdAgregados;


    public Integer getIdMenu() {
        return IdMenu;
    }

    public void setIdMenu(Integer idMenu) {
        IdMenu = idMenu;
    }

    public List<Integer> getIdAgregados() {
        return IdAgregados;
    }

    public void setIdAgregados(List<Integer> idAgregados) {
        IdAgregados = idAgregados;
    }
}
