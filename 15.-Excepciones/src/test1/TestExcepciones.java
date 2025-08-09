
package test1;
import static Aritmetica1.Aritmetica.division;
import Excepciones1.OperacionExcepcion;

public class TestExcepciones {
    public static void main(String[] args) {
         int resultado = 0;
     
          try{
          //resultado = 10/0;
          
           resultado = division(10,0);
           /*
           Se arroja una excepcion, en este caso es de tipo OperacionExcepcion y
           se asigna a la variable e.
           
            Procesar las excepciones de menor jerarquia, la clase padre
            Exception debe ir al final
           */
          } 
          
           catch(OperacionExcepcion e){
               System.out.println("Ocurrio un error de tipo OperacionExcepcion");
               System.out.println(e.getMessage());
           }
          
          /*
           almacena la exception que arroja en la linea 10 en
           resultado = 10/0 y tambien en resultado = division(10,0)
           en caso de que no estuviera el catch(OperacionExcepcion e)
          */
          catch(Exception e){
              System.out.println("Ocurrio un error de tipo Exception");
              
              /*
              Imprime la pila de excepciones, ya que cuando trabajamos con excepciones,
              una excepcion puede generar a su vez otra excepcion y asi de manera
              encadenada.
              
              por lo tanto si tenemos mas de una excepcion que a su vez provoco otra
              excepcion se le conoce como pila de excepciones.
              
              */
              /*
              Syste.out dentro de este metodo es para que muestre la salida en consola.
              */
           e.printStackTrace(System.out);
           
          }
          /*
           Cierra recursos como conexion de base de datos o archivos
          */
          finally{
              System.out.println("Se reviso la division entre cero");
          }
          
          System.out.println("resultado = " + resultado);
}  
    }
   
