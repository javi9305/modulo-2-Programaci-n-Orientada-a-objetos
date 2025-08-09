
package Aritmetica2;

import Excepciones2.OperacionExcepcion;

public class Aritmetica {
    public static int division(int numerador, int denominador){
     
        /*
        Arrojar(throw) una excepcion, indicamos que vamos a crear un objeto
        de tipo Excepcion.
        
        se propaga al metodo que hizo la llamada, este caso el metodo que hizo
        la llamada al metodo division fue el metodo main.
        
        */
        if(denominador == 0){
         throw new OperacionExcepcion("Division entre cero");
        }
         return numerador/denominador;
     
    }
   
}
