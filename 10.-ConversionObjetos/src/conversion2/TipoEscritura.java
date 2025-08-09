
package conversion2;


public enum TipoEscritura {
    CLASICO("Escritura a Mano"),
    MODERNO("Escritura Digital");
    
    
    private final String descripcion;
    
    //Constructor
    private TipoEscritura(String descripcion){
     this.descripcion = descripcion;
    }
    
    public String getDescripcion(){
       return this.descripcion;
    }
}
