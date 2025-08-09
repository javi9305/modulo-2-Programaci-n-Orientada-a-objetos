
package paquete2;

import paquete1.Clase1;


public class Clase4 {
    
    //Constructor
    public Clase4(){
    
    new Clase1();//llamada al constructor publico
    
    /*
     Estos 2 constructores marcan error
    
    new Clase1("uno","dos"); -> llamada al contructor protected
    new Clase1("uno","dos","tres"); -> llamada al constructor default o package
   
    */
    
    /*
     los constructores privados no pueden ser llamados desde otras clases
     sin importar si estamos en el mismo paquete
    
     marca error porque es privado
     new Clase1("uno","dos","tres","cuatro"); llamada al constructor privado
    */
    
    
    }
    
    public void pruebaDesdeClase4(){
      Clase1 c1 = new Clase1();
        System.out.println("atributo publico: " + c1.atributoPublico);
        
        /*
        Estos 3 atributos marcan error porque la Clase1 esta en otro paquete
        
        System.out.println("atributo protegido: " + c1.atributoProtegido);
        System.out.println("atributo default o package: " + c1.atributoDefault);
        System.out.println("atributo privado:" + c1.atributoPrivado);
        */
        
        System.out.println("");
    
        System.out.println("Metodo publico: " + c1.metodoPublico());
        
        /*
        Estos 3 metodos marcan error porque la Clase1 esta en otro paquete
        
        System.out.println("Metodo protegido:" + c1.metodoProtegido());
        System.out.println("metodo default o package: " + c1.metodoDefault());
        System.out.println("Metodo privado: " + metodoPrivado());
        
        */
        
    }
    
    public static void main(String[] args) {
        Clase4 c4 = new Clase4();
        c4.pruebaDesdeClase4();
    }
    
}
