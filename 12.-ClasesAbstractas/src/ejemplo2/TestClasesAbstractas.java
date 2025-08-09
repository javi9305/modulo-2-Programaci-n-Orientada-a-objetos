
package ejemplo2;
import domain2.*;

public class TestClasesAbstractas {
    public static void main(String[] args) {
       
        /*
        No se puede crear un objeto de una clase abstracta
         FiguraGeometrica figura = new Rectangulo("Rectangulo");
        */
        
        //Se realiza upcasting, se asigna referencia de clase hija a clase padre
        FiguraGeometrica figura = new Rectangulo("Rectangulo");
       
        //se ejecuta el metodo dibujar de la clase hija
        figura.dibujar();
    }
}
