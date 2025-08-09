
package sobreescritura2.test;

import sobreescritura2.domain.Empleado;
import sobreescritura2.domain.Gerente;

public class TestSobreescritura {
    public static void main(String[] args) {
         Gerente gerente1 = new Gerente("Juan",5000,"Sistemas");
    
         /*
         Cuando no tenemos un metodo sobreescrito( es decir si no existiera el metodo obtenerDetalles
          en la clase Gerente), se manda a llamar el metodo de la clase Empleado(Clase padre)
         */
         System.out.println("gerente1 = " + gerente1.obtenerDetalles());
         
     
         
    }
    
    
  
}
