
package modificadorprotected.test;

import modificadorprotected.paquete1.Clase1;
import modificadorprotected.paquete2.ClaseHija;


public class modificadorAccesoTest {
    public static void main(String[] args) {
        Clase1 clase1 = new Clase1("publico");
        
        /*
        Marca error 
        Cualquier clase que este fuera de modificadorprotected.paquete1 no puede utilizar
        el modificador protected en este caso Clase1.
        
        para poder acceder tiene que ser una subclase.
        
        System.out.println("clase1 = " + clase1.atributoProtected);
        clase1.metodoProtected();
        */
        
        ClaseHija claseHija = new ClaseHija();
        System.out.println("clase hija = " + claseHija);
        
        
    }
}
