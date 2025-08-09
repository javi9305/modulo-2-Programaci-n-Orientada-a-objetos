
package paquete1;


public class Clase2 {
    //Creacion de objetos para probar constructores de la Clase1
    
    //Constructor
    public Clase2(){
    
        new Clase1();//llamada al constructor publico
        new Clase1("uno","dos");//llamada al constructor protected
        new Clase1("uno","dos","tres");//llamada al constructor default o package
    
        
   /*
    los constructores privados no pueden ser llamados desde otras
    clases sin importar si estamos en el mismo paquete
        
        
        new Clase1("uno","dos","tres","cuatro");//llamada al constructor privado(marca error)
    */     
        
    }
    
    
    //Metodo
    public void pruebaDesdeClase2(){
    Clase1 c1 = new Clase1();
    
        //Mostrando atributos
        System.out.println("atributo publico: " + c1.atributoPublico);
        System.out.println("atributo protegido: " + c1.atributoProtegido);
        System.out.println("atributo default o package: " + c1.atributoDefault);
        
        //System.out.println("atributo privado: " + c1.atributoPrivado); - > marca error porque el atributo esta en otra clase
   
        System.out.println("");
        //Mostrando metodos
        System.out.println("Metodo publico:" + c1.metodoPublico());
        System.out.println("Metodo protegido: " + c1.metodoProtegido());
        System.out.println("Metodo default o package: " + c1.metodoDefault());
    
        //System.out.println("Metodo privado: " + metodoPrivado()); -> marca error porque el metodo esta en otra clase
    
    }
    
    public static void main(String[] args){
    
        Clase2 c2 = new Clase2();
        c2.pruebaDesdeClase2();
    
    }
    
}
