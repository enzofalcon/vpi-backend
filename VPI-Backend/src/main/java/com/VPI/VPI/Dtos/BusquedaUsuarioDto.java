package com.VPI.VPI.Dtos;

public class BusquedaUsuarioDto {

    private Boolean TipoCliente;
    private Boolean Bloqueado;
    private String textoBusqueda;

    public Boolean getTipoCliente() {
        return TipoCliente;
    }

    public void setTipoCliente(Boolean tipoCliente) {
        TipoCliente = tipoCliente;
    }

    public Boolean getBloqueado() {
        return Bloqueado;
    }

    public void setBloqueado(Boolean bloqueado) {
        Bloqueado = bloqueado;
    }

    public String getTextoBusqueda() {
        return textoBusqueda;
    }

    public void setTextoBusqueda(String textoBusqueda) {
        this.textoBusqueda = textoBusqueda;
    }
}
