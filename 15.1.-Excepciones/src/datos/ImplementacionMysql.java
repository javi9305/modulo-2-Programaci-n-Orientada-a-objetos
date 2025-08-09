
package datos;

import excepciones.*;
public class ImplementacionMysql  implements AccesoDatos{
    private boolean simularError;
    
    /*
     Tenemos varias opciones:
     Podemos reportar desde clases padres hasta clases hijas,
     recordemos que la clase padre es Exception, posteriormente
     tenemos AccesoDatosEx y porteriormente tenemos EscrituraDatosEx
   
    */
    
    @Override
    public void insertar() throws AccesoDatosEx{
     if(this.simularError){
      throw new EscrituraDatosEx("Error de escritura de datos");
     }
     else{
         System.out.println("Insertar desde Mysql");
     }
    
    }

    @Override
    public void listar() throws AccesoDatosEx {
     if(this.simularError){
      throw new LecturaDatosEx("Error de lectura de datos");
     }
     else{
         System.out.println("Listar desde Mysql");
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
