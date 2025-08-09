
package Test1;

import Dominio1.Empleado;


public class ClaseObject {
    public static void main(String[] args) {
        
        /*
         las variables e1 y e2 aparentemente imprimiran la misma direccion de 
         memoria, pero esto sucede porque su contenido es igual
         es decir los atributos estan relacionados 
         con la implementacion del metodo hashcode el cual regresan
         el mismo valor del hashcode (valor del hashcode - > Empleado@4ae6a103)
        */
        
        
        Empleado e1 = new Empleado("juan",1000);
        System.out.println("e1 = " + e1); //imprime esto: Empleado@4ae6a103
        Empleado e2 = new Empleado("juan",1000);
        System.out.println("e2= " + e2);  //imprime esto: Empleado@4ae6a103
        
        
        System.out.println("objetos iguales: " + (e1 == e2));
        
        compararObjetos(e1,e2);
        
      
        

    }
    
    /*
    Debido a que son los mismos valores(al imprimir e1 y e2) el codigo hashcode
    en este caso en la plataforma(netbeans) que estamos utilizando, nos da el
    mismo valor pero dependiendo de la plataforma el valor
    podria varia, ya que al ser 2 objetos distintos no necesariamente tiene que
    ser iguales los valores hascode.
    
    el hascode recordemos que es un valor unico, que se asigna a cada uno de los
    objetos generandose a partir de los valores asignados a cada uno de los atributos
    de nuestro objeto.
    */
    
      
        private static void compararObjetos(Empleado e1, Empleado e2){
            System.out.println("e1 = " + e1);
            System.out.println("e2 = " + e2);
            
            //Revision por referencia
            if(e1 == e2){
                System.out.println("Los objetos tienen la misma direccion de memoria");
            }
            
            else{
                System.out.println("Los objetos tienen distinta direccion de memoria");
            }
            
            //Revision del metodo equals
            if(e1.equals(e2)){
                System.out.println("Los objetos tiene el mismo contenido");
            }
            else{
                System.out.println("Los objetos No tienen el mismo contenido");
            }
            
            
            //Revisamos el metodo hashCode
            /*recordemos que es un valor entero que representa al objeto en este
              momento segun los valores que contiene cada uno de los atributos
            */
            if(e1.hashCode() == e2.hashCode()){
                System.out.println("Los objetos tienen el mismo codigo hash");
                System.out.println("e1 = " + e1.hashCode());
                System.out.println("e2 = " + e2.hashCode());
            }
            
            else{
                System.out.println("los objetos no tienen el mismo codigo hash");
            }
        
        }
    
    
}
