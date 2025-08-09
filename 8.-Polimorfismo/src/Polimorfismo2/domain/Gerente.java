
package Polimorfismo2.domain;


public class Gerente extends Empleado {
    
     private String departamento;
     
    /*
     Como el constructor de la clase Empleado no tiene constructor vacio,
     pide sus argumentos
    */

    public Gerente(String nombre, double sueldo, String departamento) {
        super(nombre, sueldo);
        this.departamento = departamento;
    }
     
     /*
      Para mostrar el atributo departamento se sobreescribe el metodo 
      "obtenerDetalles" de la clase Empleado
     */
    
     @Override
     public String obtenerDetalles(){
       return super.obtenerDetalles() + ", departamento: " + this.departamento;
     }
     
     

    
}
