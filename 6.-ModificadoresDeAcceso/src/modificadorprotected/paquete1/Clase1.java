
package modificadorprotected.paquete1;


public class Clase1 {
    protected String atributoProtected = "Valor atributo protected";
    
    protected Clase1(){
        System.out.println("Constructor protected");
    }
    
    /*Se crea este constructor porque no se va poder crear un objeto
      con el constructor que tiene protected */

    public Clase1(String arg){
        System.out.println("Constructor publico");
    }
    
    protected void metodoProtected(){
        System.out.println("Metodo protegido");
    }

}
