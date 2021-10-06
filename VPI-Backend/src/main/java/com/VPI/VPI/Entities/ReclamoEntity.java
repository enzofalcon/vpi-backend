package com.VPI.VPI.Entities;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="reclamos")
public class ReclamoEntity {
    @Id
    private String idReclamo;
    private EstadoReclamo estado;
    private TipoReclamo tipo;
    private String comentario;
    private Date fecha;

    public enum TipoReclamo {Reembolso,
        Compensacion}
    public enum EstadoReclamo {Pendiente,
        Reembolsado, Rechazado,
        Coompensado}


    /*Relaciones*/

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "idPedido",referencedColumnName = "idPedido")
    private PedidoEntity pedido;

}
