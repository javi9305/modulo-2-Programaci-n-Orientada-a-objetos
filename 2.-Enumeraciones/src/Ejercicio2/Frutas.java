
package Ejercicio2;


public enum Frutas {
    FRESA(12),
    NARANJA(14),
    MANDARINA(17),
    MELON(18),
    SANDIA(24);
    
    private final int cantidad;
    
    private Frutas(int cantidad){
     this.cantidad = cantidad;
    }

  

    public int getCantidad() {
        return cantidad;
    }
    
    
}
