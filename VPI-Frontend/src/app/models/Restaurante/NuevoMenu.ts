export class NuevoMenu {

    Restaurante_id: string;
    nombre: string;
    categoria: string;
    promocion: boolean;
    descripcion: string;
    costo: number;
    descuento: number;
    imagen: string;
    
    

    constructor(  Restaurante_id: string, nombre: string, categoria: string, promocion: boolean,
        descripcion: string, costo: number, descuento: number, imagen: string)
        {
            this.Restaurante_id = Restaurante_id;
            this.nombre = nombre;
            this.categoria = categoria;
            this.promocion = promocion;
            this.descripcion = descripcion;
            this.costo = costo;
            this.descuento = descuento;
            this.imagen = imagen;
     
    }

}
