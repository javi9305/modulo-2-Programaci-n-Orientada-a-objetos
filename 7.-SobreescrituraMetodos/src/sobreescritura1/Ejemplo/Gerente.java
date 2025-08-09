
package sobreescritura1.Ejemplo;


public class Gerente extends Empleado {
    private String departamento;
    
    public Gerente(String nombre, double sueldo, String departamento){
     super(nombre,sueldo);
     this.departamento = departamento;
    
    }
    
    //sobreescribimos el metodo obtenerDetalles de la clase padre Empleado
    @Override
    public String obtenerDetalles(){
     return "Nombre: " + this.nombre + ", sueldo: " + this.sueldo + ", departamento: " + this.departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    
}
