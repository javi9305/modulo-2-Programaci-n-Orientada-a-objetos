
package Polimorfismo1.ejemplo;


public class Gerente extends Empleado {
    private String departamento;

    public Gerente(String nombre,double sueldo, String departamento) {
        super(nombre, sueldo);
        this.departamento = departamento;
    }
    
    //sobreescribimos el metodo padre heredado (Clase Empleado)}
    
   
 

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }


   
    
}
