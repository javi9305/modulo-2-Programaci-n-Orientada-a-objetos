
package domain;


public class Division {
   private int numerador;
   private int denominador;
   
   /*
   Para indicar que este constructor puede arrojar una excepcion
   usamos la palabra reservada throws.
   
   lo que vamos a hacer es indicar que este constructor
   posiblemente dentro de su codigo puede arrojar una excepcion de tipo
   OperacionExcepcion
   
   */
   
   
   public Division(int numerador, int denominador) throws OperacionExcepcion{
   
       this.numerador = numerador;
       this.denominador = denominador;
       
       /*
        Con esto estamos arrojando una nueva excepcion del tipo 
        de la clase que hemos creado del tipo Excepcion(clase OperacionExcepcion)
       
       */
       
       if(this.denominador == 0){
        throw new OperacionExcepcion("Denominador igual a cero");
       }
       
       
    
   }
   
   public void visualizarOperacion(){
       System.out.println("El resultado de la division es: " + this.numerador / this.denominador);
    }
   
   
}
