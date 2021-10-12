package com.VPI.VPI.Dtos;

public class RechazoRestauranteDTO {

    private String idRestaurante;

    private String motivoRechazo;

    public RechazoRestauranteDTO(String idRestaurante, String motivoRechazo) {
        this.idRestaurante = idRestaurante;
        this.motivoRechazo = motivoRechazo;
    }

    public String getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(String idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public String getMotivoRechazo() {
        return motivoRechazo;
    }

    public void setMotivoRechazo(String motivoRechazo) {
        this.motivoRechazo = motivoRechazo;
    }
}
