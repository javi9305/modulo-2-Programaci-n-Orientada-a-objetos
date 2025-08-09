
package paquete2;

import paquete1.Clase1;


public class Clase3 extends Clase1 {
    
    //Constructor
    public Clase3(){
    //llamada al constructor padre
    //new Clase1("uno","dos"); -> no se puede usar este new Clase1 porque esta marcado como protected, por eso se usa el super.
    super("uno","dos");//podemos hacer uso de los elementos marcados como protegidos desde otro paquete
     
    new Clase1(); //llamada al constructor publico
    
    //new Clase1("uno","dos","tres"); -> marca error porque el constructor default de la clase 1 esta en otro paquete
    
    
    
    /*
    los constructores privados no pueden ser llamados desde otras clases
    sin importar si estamos en el mismo paquete.
    
    new Clase1("uno","dos","tres","cuatro"); -> marca error, llaamda al constructor privado
    */
    }
    
   
    
    public void pruebaDesdeClase3(){
    Clase1 c1 = new Clase1();
        System.out.println("atributo publico: " + c1.atributoPublico);
       // System.out.println("atributo protegido: " c1.atributoProtegido); -> marca error, porque no se puede llamar desde su referencia en este caso c1
        System.out.println("atributo protegido: " + atributoProtegido);//se puede usar directamente porque hereda de la Clase1 el atributo
      
       //System.out.println("atributo default o package: " c1.atributoDefault); -> marca error
       
       //System.out.println("atributo privado: " + c1.atributoPrivado); -> marca error
    
        System.out.println("");
       
        System.out.println("Metodo publico: " + c1.metodoPublico());
        System.out.println("Metodo protegido: " +  metodoProtegido());
        
        //System.out.println("Metodo default o package: " + c1.metodoDefault); -> marca error
        //System.out.println("Metodo privado: " + metodoPrivado()); -> marca error
    }
    
    public static void main(String[] args) {
        Clase3 c3 = new Clase3();
        c3.pruebaDesdeClase3();
    }
    
    
}
    

