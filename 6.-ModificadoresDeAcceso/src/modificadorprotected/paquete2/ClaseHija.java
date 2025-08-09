
package modificadorprotected.paquete2;

import modificadorprotected.paquete1.Clase1;


public class ClaseHija extends Clase1{
    
    
   public ClaseHija(){
    super(); //manda a llamar al constructor protegido de la clase Clase1 del paquete 
    this.atributoProtected = "modificacion atributo protected";
       System.out.println("Atributo protegido = " + this.atributoProtected);
       
    this.metodoProtected();
   } 
  
}
