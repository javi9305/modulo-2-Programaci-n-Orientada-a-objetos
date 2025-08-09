
package modificadorprivate;


public class ClaseHija extends Clase1 {
    
    public ClaseHija(){
       super("Publico");
       /*
       Marca error ya que tiene el modificador privado
       this.atributoPrivado = "Modificacion atributo privado";
       this.metodoPrivado();
    
        */
}
    
}
