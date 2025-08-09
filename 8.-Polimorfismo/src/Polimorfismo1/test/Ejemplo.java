
package Polimorfismo1.test;

import Polimorfismo1.ejemplo.Empleado;
import Polimorfismo1.ejemplo.Gerente;


public class Ejemplo {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Juan",1000);
        imprimirDetalles(empleado);
        
        Gerente gerente = new Gerente("Karla",2000,"finanzas");
        imprimirDetalles(gerente);
        
    }
    
    public static void imprimirDetalles(Empleado empleado){
    
       
        System.out.println("Empleado = " + empleado.obtenerDetalles());
    }
    
    
    
}
