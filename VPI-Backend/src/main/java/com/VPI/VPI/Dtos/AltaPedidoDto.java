package com.VPI.VPI.Dtos;

import com.VPI.VPI.Entities.ItemEntity;

import javax.validation.constraints.NotBlank;
import java.util.List;

public class AltaPedidoDto {

    @NotBlank
    private Boolean pagoOnline;
    @NotBlank
    private Boolean pagoAcreditado;
    private String comentario;
    private Double precioTotal;
    private List<ItemEntity> items;
}
