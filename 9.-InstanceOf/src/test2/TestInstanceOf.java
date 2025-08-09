
package test2;
import domain2.*;

public class TestInstanceOf {
    public static void main(String[] args) {
        
        Empleado empleado = new Empleado("Juan",5000);
        determinarTipo(empleado);
        
        empleado = new Gerente("Karla",10000,"contabilidad");
        
        
       
    }
    
    /*
     determina el tipo en tiempo de ejecucion, el instanceof dice
     de que tipo es la referencia que esta apuntando cierta variable.
    
    */
     public static void determinarTipo(Empleado empleado){
    
        /*
         si la variable local empleado es una instancia de la clase hija(gerente)
         la variable empleado esta apuntando a un objeto en memoria de tipo gerente
         */
        if(empleado instanceof Gerente){
            System.out.println("Es de tipo gerente");
            
        /*
        1° forma conversion
        
            Gerente gerente = (Gerente)empleado;
            System.out.println("Gerente = " + gerente.getDepartamento());
            
         2° forma conversion
            
            ((Gerente)empleado).getDepartamento();
        */    
            
             
        }
        
        //si no fue de tipo hijo(gerente)preguntamos si no es de tipo padre(empleado)
        /*
        preguntar de mas especifico a menos especifico por ejemplo:
        Gerente - Empleado - Object
        */
        else if(empleado instanceof Empleado){
           
            System.out.println("Es de tipo empleado");
        
        }
        
        else if(empleado instanceof Object){
            System.out.println("Es de tipo Object");
        
        }
               
        }
    
/*
Razon por la que se debe ser mas especifico a menos especifico.
     
si se usa 3 if en cada instanceof nos va a responder verdadero para diferentes casos,
por ejemplo la variable empleado no solo va a responder que es de tipo empleado sino
     de tipo Object, el unico caso que no es verdadero es el de tipo gerente ya que
     la variable local esta apuntando a un objeto de tipo Empleado.
     
     
 Empleado empleado = new Empleado("Juan",5000); -> ESTA APUNTANDO A LA CLASE PADRE EMPLEADO.

     
  public static void determinarTipo(Empleado empleado){    
 if(empleado instanceof Gerente) {
             System.out.println("Es de tipo Gerente");
         
         }
      
 if(empleado instanceof Empleado){
         
   System.out.println("Es de tipo Empleado");         
         }
         
 if(empleado instanceof Object){
   System.out.println("Es de tipo Object");
         }
     }
IMPRIME:
ES DE TIPO EMPLEADO.
ES DE TIPO OBJECT.     
    
Responde verdadero para el mismo tipo o tipos mas genericos pero no a tipo mas especificos     
 */    
     
     
     
     
}
