
package Polimorfismo2.test;

import Polimorfismo2.domain.Empleado;
import Polimorfismo2.domain.Gerente;


public class TestPolimorfismo {
    public static void main(String[] args) {
        //Sin polimorfismo
        System.out.println("Sin polimorfismo");
        Empleado empleado = new Empleado("Juan",5000);
       
        System.out.println("empleado = " + empleado.obtenerDetalles());
        
        Gerente gerente = new Gerente("Karla",1000,"contabilidad");
        
        /*
        la variable de tipo Empleado(Empleado empleado) puede almacenar la referencia
        de tipo gerente.
        
        empleado = new Gerente("Karla,1000,contabilidad")
        */
        
        System.out.println("gerente = " + gerente.obtenerDetalles());
        
        System.out.println("");
        
        //Con polimorfismo
        System.out.println("Con polimorfismo");
        imprimir(empleado);
        imprimir(gerente);
        
        /*
        Definimos un metodo que se va a encargar de llamar el metodo
        obtenerDetalles, el cual se va a ejecutar dependiendo el
        tipo de la referencia recibida por el parametro por ejemplo
        si recibe un objeto Empleado se ejecutara su metodo obtenerDetalles
         de lo contrario se ejecuta el metodo sobreescrito obtenerDetalles
         del objeto Gerente
        
        */
        
        
    
    }
    
    public static void imprimir(Empleado empleado){
    
    String detalles = empleado.obtenerDetalles();
    System.out.println("empleado = " + detalles);
    
    }
     
    
}
