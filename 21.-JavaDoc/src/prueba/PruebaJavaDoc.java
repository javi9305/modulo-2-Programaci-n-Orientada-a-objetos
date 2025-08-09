
package prueba;
/*
 Derechos reservados por javier gonzalez
 para generar el javadoc, damos clic derecho sobre el proyecto y 
 damos clic en la opciones generate javadoc
*/
import com.gm.javadoc.Aritmetica;

/**
 * Clase para probar concepto de JavaDoc
 * @author javier gonzalez
 * @version 1.0
 */


public class PruebaJavaDoc {
    /**
     * Metodo que ejecuta la prueba de la clase Aritmetica
     * @param args es un arreglo de tipo String de la linea de comandos
     */
    
    public static void main(String[] args) {
        Aritmetica aritmetica1 = new Aritmetica(3,2);
        int resultado = aritmetica1.sumar();
        System.out.println("Resultado = " + resultado);
    }
}
