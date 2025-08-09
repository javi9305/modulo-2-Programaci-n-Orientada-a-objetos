
package Aritmetica1;

import Excepciones1.OperacionExcepcion;


public class Aritmetica {
    /*Debemos indicar a este metodo que posiblemente puede arrojar una excepcion
      posiblemente de manera interna este metodo podria lanzar una excepcion
    */
  public static int division(int numerador, int denominador) throws OperacionExcepcion{
  
   if(denominador == 0){
    /*
     Arrojar(throw) una excepcion, indicamos que vamos a crear un objeto de tipo
     Excepcion.
    
    Se propaga al metodo que hizo la llamada, este caso el metodo que hizo la llamada
    al metodo division fue el metodo main.
    */
    throw new OperacionExcepcion("Division entre cero");
   }
  
   return numerador/denominador;
  } 
}
