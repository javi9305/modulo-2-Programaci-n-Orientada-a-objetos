
package conversion1;


public class Escritor extends Empleado{
    
    //Atributo de tipoEscritura con enum
    TipoEscritura tipoEscritura;
    
    
    public Escritor(String nombre, double sueldo, TipoEscritura tipoEscritura){
     super(nombre,sueldo);
     this.tipoEscritura = tipoEscritura;
     
    }
    
    
    @Override
    public String obtenerDetalles(){
        /*tipoEscritura manda a llamar al metodo getDescripcion*/
     return super.obtenerDetalles() + ",tipoEscritura: " + tipoEscritura.getDescripcion();
    }
    
    public TipoEscritura getTipoEscritura(){
       return this.tipoEscritura;
    }
    
    public String getTipoDeEscrituraEnTexto(){
      return tipoEscritura.getDescripcion();
    }
    
}
