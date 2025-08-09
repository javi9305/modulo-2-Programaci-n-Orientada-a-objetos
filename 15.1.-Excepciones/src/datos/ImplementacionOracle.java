
package datos;

import excepciones.*;
public class ImplementacionOracle implements AccesoDatos {
    private boolean simularError;
    
    @Override
    public void insertar() throws AccesoDatosEx{
     if(this.simularError){
      throw new EscrituraDatosEx("Error de escritura de datos");
     }
     
     else{
         System.out.println("Insertar desde oracle");
     }
    
    }

    @Override
    public void listar() throws AccesoDatosEx {
     if(this.simularError){
       throw new LecturaDatosEx("Error de lectura de datos");
     }
     else{
         System.out.println("Listar desde oracle");
     
     }
    }

    @Override
    public void simularError(boolean simularError) {
    this.simularError = simularError;
    }
    
    public boolean isSimularError(){
     return this.simularError;
    }
    
}
