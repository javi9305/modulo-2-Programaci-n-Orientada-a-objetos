
package test;


public class TestAutoboxingUnboxing {
    public static void main(String[] args) {
        /*
        Clases envolventes de tipos primitivos
        
        utilizamos las clases envolventes porque contienen atributos y metodos.
        los algoritmos que hacen demasiados calculos usan los tipos primitivos.
        
        int - Integer
        long - Long
        float - Float
        double - Double
        boolean - Boolean
        byte - Byte
        char - Character
        short - Short
       
        */
        
   /*
        - Integer es la clase envolvente asociada al int.
        - Literal primitiva de tipo entero se convierte a un tipo Obj a esto
          se le conoce como autoboxing        
   */
   Integer entero = 10; //autoboxing
   System.out.println("entero = " + entero);
   System.out.println("entero = " + entero.toString());//literal de tipo String
   System.out.println("entero double = " + entero.doubleValue());
   
   
   //unboxing, se extrae la literal de Integer
   int entero2 = entero; //unboxing
        System.out.println("entero2 = " + entero2);
   
  }

  
    
}
