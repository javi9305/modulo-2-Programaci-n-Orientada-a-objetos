
package test;


public class AutoboxingUnboxing { //se conoce como clases envolventes
    public static void main(String[] args) {
        //Autoboxing donde envolvemos tipos primitivos en clases wrapper o envolventes
        Integer enteroObj = 10;
        System.out.println("entero = " + enteroObj);
        System.out.println("entero = " + enteroObj.intValue());//uso de metodo con Integer
        
        
        //unboxing (extraemos el tipo primitivo del objeto envolvente), inverso al autoxing
        /*
        De forma automatica el compilador va a extraer el valor entero que contiene
        este objeto y lo asignara a la variable primitiva.
        */
        int entero = enteroObj; 
        System.out.println("entero = " + entero);
        
        //Autoboxing para un float
        Float floatObj = 15.4F;
        System.out.println("floatObj = " + floatObj);
        
        //Unboxing para un float
        float flotante = floatObj;
        System.out.println("flotante = " + flotante);
    
        
        //Conversion con un metodo de float a int
        System.out.println("int a partir del float = " + floatObj.intValue());
        
        
        //Autoboxing para un boolean
        Boolean booleanObj = true;
        System.out.println("booleanObj = " + booleanObj);
        
        //unboxing para un boolean
        boolean booleano = booleanObj;
        System.out.println("booleano = "+ booleano);
    }
    
}
