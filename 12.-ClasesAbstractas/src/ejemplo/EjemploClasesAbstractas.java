
package ejemplo;

import domain.*;

public class EjemploClasesAbstractas {
    public static void main(String[] args) {
        /*
         va a apuntar a un objeto de la clase hija(objeto de tipo rectangulo)
        
         estamos creando un objeto de la clase hija y lo estamos asignando a una
         variable llamada rectangulo de tipo padre
        */
        
        FiguraGeometrica rectangulo = new Rectangulo("Rectangulo");
        System.out.println(rectangulo);
        rectangulo.dibujar();
        
        FiguraGeometrica triangulo = new Triangulo("Triangulo");
        System.out.println(triangulo);
        triangulo.dibujar();
        
        
        FiguraGeometrica circulo = new Circulo("circulo");
        System.out.println(circulo);
        circulo.dibujar();
    }
}
