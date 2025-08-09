
package test;

import domain.Division;
import domain.OperacionExcepcion;

public class ManejoExcepciones {
    /*
    
    1° forma
    - se va a propagar la excepcion
      Este metodo posiblemente pueda arrojar una excepcion de OperacionExcepcion
      la misma que arroja el constructor de Division
    
     lo que estamos haciendo es propagar la excepcion y en la consola en
     dado caso que suceda una excepcion, entonces se va a a visualizar
     el error.
    
    */
    
    public static void main(String[] args) throws OperacionExcepcion {
        Division division = new Division(10,2);
    }
    
    
    /*
    Manejaremos otra manera para que nuestro programa no termine de forma abrupta,
    envolveremos la excepcion en un bloque try y catch
    
     public static void main(String[] args) {
       
    try{
      Division division = new Division(10,2);
      interceptar el error, en ex se hace el catch de la excepcion
    } catch(OperacionExcepcion ex){
       System.out.println(ex.getMessage()); //muestra el mensaje de la excepcion
       System.out.println();
      }
    
    el programa continua a pesar de la excepcion sin ningun problema
    
    system.out.println("El programa continua...");
    
    //Podemos llamar la pila de excepciones
         ex.printStackTrace();
    
    }
    
    
    */
    
   
}
