export class Direccion {

    nombre: string;
    principal: boolean;
    calle: string;
    esquina: string;
    numero: string;
    apto: string;
    Barrio: string;
       

    constructor( nombre: string, principal: boolean, calle: string, esquina: string, numero: string,
        apto: string, Barrio: string)
        {
      
          this.nombre = nombre;
          this.principal = principal;
          this.calle = calle;
          this.esquina = esquina;
          this.esquina = esquina;
          this.numero = numero;
          this.apto = apto;
          this.Barrio = Barrio;
           
    }

}
