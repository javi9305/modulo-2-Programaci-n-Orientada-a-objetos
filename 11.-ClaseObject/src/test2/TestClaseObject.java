
package test2;

import dominio2.Empleado;


public class TestClaseObject {
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Juan",5000);
        Empleado empleado2 = new Empleado("Juan",5000);
        
        
        if(empleado1 == empleado2){
            System.out.println("Tienen la misma referencia en memoria");
        }
        else{
            System.out.println("Tienen distintas referencias en memoria");
        }
        
        //Compara contenidos de los objetos
        if(empleado1.equals(empleado2)){
        
            System.out.println("Los objetos son iguales en contenido");
        }
        else{
           
            System.out.println("los objetos son distintos en contenido");
        }
        
        if(empleado1.hashCode() == empleado2.hashCode()){
        
            System.out.println("El valor hashcode es igual");
            System.out.println(empleado1.hashCode());
            System.out.println(empleado2.hashCode());
        
        }
        
        else{
            System.out.println("El valor hashcode es distinto");
            System.out.println(empleado1.hashCode());
            System.out.println(empleado2.hashCode());
        
        }
        
    }
}
