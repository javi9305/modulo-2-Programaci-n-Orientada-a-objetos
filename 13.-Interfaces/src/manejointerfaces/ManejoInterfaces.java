
package manejointerfaces;

import datos1.*;
public class ManejoInterfaces {
    public static void main(String[] args) {
        AccesoDatos datos = new ImplementacionOracle();
        datos.insertar();
        
        datos = new ImplementacionMysql();
        datos.insertar();
        
        System.out.println(AccesoDatos.MAX_REGISTROS);
    }
}
