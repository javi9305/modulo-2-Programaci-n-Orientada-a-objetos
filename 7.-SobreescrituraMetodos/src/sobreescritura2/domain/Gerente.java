
package sobreescritura2.domain;


public class Gerente extends Empleado {
    private String departamento;
    
    /*
    Como el constructor de la clase empleado(clase padre) no tiene un constructor
    vacio, pide sus argumentos
    
    */
    
    public Gerente(String nombre, double sueldo, String departamento){
     
        super(nombre,sueldo);
        this.departamento = departamento;
    }
    
    /*
    para mostrar el atributo departamento se sobreescribe el metodo
    obtenerDetalles de Empleado (clase Padre)
    
    */
    
    @Override
    public String obtenerDetalles(){
     return super.obtenerDetalles() + ", departamento: " + this.departamento;
    }
    
    
}
