
package datos1;


public interface AccesoDatos {
    /*
     El compilador en automatico va a hacer una constante esta variable
     ya no seria necesario colocar:
    
     Public static final MAX_REGISTROS = 10;
    
     esto solamente dentro de interfaces
    */
    
    int MAX_REGISTROS = 10;
    
    /*
     public y abstract se agregan en automatico en una interface
    
     public abstract void insertar();
     public abstract void listar();
    */
    
    void insertar();
    void listar();
}
