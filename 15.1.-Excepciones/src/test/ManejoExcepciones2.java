
package test;

import datos.*;
import excepciones.*;



public class ManejoExcepciones2 {
    public static void main(String[] args) {
        AccesoDatos datos = new ImplementacionMysql();
        datos.simularError(true);
        
        ejecutar(datos,"listar");
        
        AccesoDatos datos2 = new ImplementacionOracle();
        datos2.simularError(false);
        
        ejecutar(datos2, "insertar");
        
    }
    
    
    private static void ejecutar(AccesoDatos datos, String accion){
    
     if("listar".equals(accion)){
     
         try {
             datos.listar();
             /*
             bien podriamos quedarnos con la excepcion mas generica: Exception
             o mas especifica: LecturaDatosEx, ya es decision nuestra
             que tipo de excepcion queremos procesar, a nivel mas generico
             o mas detallado
             */
         } catch (LecturaDatosEx ex) {
             System.out.println("Error de lectura");
             /*
              con el system.out, manda la excepcion a la consola.
             */
             ex.printStackTrace(System.out);
         } catch (AccesoDatosEx ex) {
              System.out.println("Error acceso a datos");
              ex.printStackTrace(System.out);
         }
         
          catch (Exception ex) {
              System.out.println("Error general");
              ex.printStackTrace(System.out);
         }
         
         finally{
             /*
             siempre se va a ejecutar finally ocurra un error o no
             normalmente se usa para cerrar una conexion de base de datos
             que tengamos abierta
             */
             System.out.println("Procesar finally es opcional pero siempre se va a ejecutar");
         }
     
     
     }
     
     else if("insertar".equals(accion)){
     
         try {
             datos.insertar();
             //Tambien pueden ir las excepciones mas especificas como en listar
         } catch (AccesoDatosEx ex) {
             System.out.println("Excepcion de acceso a datos");
             ex.printStackTrace(System.out);
         }
         
         finally{
             System.out.println("Procesar finally es opcional");
         }
     
     }
     
     else{
         System.out.println("No se proporciono ninguna accion conocida");
     }
    
    }
    
    
}
