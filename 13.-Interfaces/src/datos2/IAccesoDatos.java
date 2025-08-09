
package datos2;


public interface IAccesoDatos {
    int MAX_REGISTRO = 10;
    
    /*
    En automatico el compilador agregara la palabra abstract si nosotros
    no la agregamos
    */
    
    void insertar();
    
    void listar();
    
    void actualizar();
    
    void eliminar();
    
    /*
    Con esta interfaz lo que estamos haciendo es obligando a las clases que
    quieran implementar el comportamiento de las interfaces(metodos) agregar
    la implementacion es decir en las clases implmentacionMysql y implementacionOracle
    */
}
