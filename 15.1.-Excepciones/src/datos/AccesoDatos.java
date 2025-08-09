
package datos;

import excepciones.AccesoDatosEx;


public interface AccesoDatos {
    
    /*
    El compilador en automatico va a hacer una constante esta variable
    ya no seria necesario colocar:
    
    public static final MAX_REGISTROS = 10;  esto aplica solamente
    dentro de una interface
    
    */
    
    int MAX_REGISTROS = 10;
    
    /*
    public y abstract se agregan en automatico en una interface
    
    public abstract void insertar();
    public abstract void listar();
   
    */
    
    void insertar()throws AccesoDatosEx;
    void listar()throws AccesoDatosEx;
    void simularError(boolean simularError);
}
