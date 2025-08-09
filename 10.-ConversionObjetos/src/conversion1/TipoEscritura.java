
package conversion1;


public enum TipoEscritura {
    CLASICO("Escritura a mano"),
    MODERNO("Escritura digital");
    
    //Atributo
    private final String descripcion;
    
    private TipoEscritura(String descripcion){
      this.descripcion = descripcion;
    }
    
    public String getDescripcion(){
      return this.descripcion;
    }
}
