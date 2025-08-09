
package genericos2;


public class ClaseGenerica <T> {
    T objeto;
    
    
    public ClaseGenerica(T objeto){
      this.objeto = objeto;
    }
    
    public void obtenerTipo(){
     //Mandamos a imprimir el tipo que se utilizo
        System.out.println("El tipo T es: " + objeto.getClass().getSimpleName());
    }
}
