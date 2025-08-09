
package test2;

import domain2.Persona;

/*
Var no puede ser usado en arreglos ni en los tipos de clases
por ejemplo var persona no se puede tendria que ser Persona persona

*/
public class TestForEach {
    public static void main(String[] args) {
        int edades[] ={5,6,8,9};
        
        for(int edad : edades){
            System.out.println("edad = " + edad);
        }
        
        //Foreach con objetos
        Persona personas[] = {new Persona("Juan"),new Persona("Karla"),new Persona("Agustin")};
      
        for(Persona persona: personas){
            System.out.println("persona = " + persona);
        }
    
    }
}
