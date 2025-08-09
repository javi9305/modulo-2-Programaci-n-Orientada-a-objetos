
package conversion2;


public class Gerente extends Empleado {
  /*
  Como el constructor de la clase empleado no tiene un constructor vacio,
  pide sus argumentos
    
    */
    private String departamento;

    public Gerente(String departamento, String nombre, double sueldo) {
        super(nombre, sueldo);
        this.departamento = departamento;
    }
    
 
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    
   //para mostrar el atributo departamento se sobreescribe este metodo que es de la clase Empleado
    @Override
    public String obtenerDetalles(){
      return super.obtenerDetalles() + ", departamento: " + this.departamento;
    }   
    
}
