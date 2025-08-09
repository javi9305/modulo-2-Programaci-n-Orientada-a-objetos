
package domain2;


public class Gerente extends Empleado{
    private String departamento;
    
    
    public Gerente(String nombre, double sueldo, String departamento){
    
        super(nombre,sueldo);
        this.departamento = departamento;
    
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
   
    /*
    para mostrar el atributo departamento se sobreescribe
    el metodo obtenerDetalles de la clase Empleado(padre)
    */
    @Override
    public String obtenerDetalles(){
     
        return super.obtenerDetalles() + ". departamento: " + this.departamento;
    }
    
    
}
