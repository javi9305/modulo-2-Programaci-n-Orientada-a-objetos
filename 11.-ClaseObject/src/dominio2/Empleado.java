
package dominio2;

import java.util.Objects;


public class Empleado {
    protected String nombre;
    protected double sueldo;

    public Empleado(String nombre, double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }
    
    public String obtenerDetalles(){
        System.out.println("Metodo de la clase padre");
        return "Nombre: " + this.nombre + ",sueldo:" + this.sueldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Empleado{" + "nombre=" + nombre + ", sueldo=" + sueldo + '}';
    }
    
    /*
    El concepto de hashcode es generar un valor entero unico, lo mas unico
    con los valores de los atributos.
    
    que la posibilidad que se repita el numero devuelto debe ser minima.
    
    hashcode ¿sirve para mostrar un valor unico por cada atributo?
    el objetivo del hashcode es generar un numero unico pero para todo tu
    objeto, si internamente los atributos tienen su propio hashcode entonces
    si aplica lo que comentas, pero el objetivo como te comento es mas bien
    generar un numero unico para cada objeto creado.
    
    
    */

    @Override
    public int hashCode() {
        /*
         internamente se hace un calculo con los valores de los atributos,
         al calculo se le conoce como un numero hash.
        */
        int hash = 7;
        hash = 61 * hash + Objects.hashCode(this.nombre);
        hash = 61 * hash + (int) (Double.doubleToLongBits(this.sueldo) ^ (Double.doubleToLongBits(this.sueldo) >>> 32));
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Empleado other = (Empleado) obj;
        if (Double.doubleToLongBits(this.sueldo) != Double.doubleToLongBits(other.sueldo)) {
            return false;
        }
        /*
        SI EL ATRIBUTO NOMBRE ES IGUAL AL OTRO ATRIBUTO DEL OBJETO 
        QUE ESTAMOS RECIENDO(COMPARA EL CONTENIDO DE LOS ATRIBUTOS)
        
        */
        return Objects.equals(this.nombre, other.nombre);
    }
    
    
    
    
    
}
