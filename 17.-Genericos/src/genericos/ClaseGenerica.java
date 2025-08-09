
package genericos;

//la letra T significa Type
public class ClaseGenerica <T>{
    //Definicion de la variable de tipo generico
    T objeto;
    
    //Constructor que inicializa el tipo a utilizar
    public ClaseGenerica(T objeto){
      this.objeto = objeto;
    }
    
    public void obtenerTipo(){
        System.out.println("El tipo T es: " + objeto.getClass().getSimpleName());
    }
    
}
