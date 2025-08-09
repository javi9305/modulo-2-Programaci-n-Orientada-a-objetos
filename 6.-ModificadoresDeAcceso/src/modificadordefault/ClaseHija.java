
package modificadordefault;


public class ClaseHija extends Clase1 {
    
    public ClaseHija(){
     super(); //manda a llamar al constructor default de la clase Clase1
     this.atributoDefault = "modificacion atributo default";
        System.out.println("Atributo default = " + this.atributoDefault);
        
        this.metodoDefault();
    }
}
