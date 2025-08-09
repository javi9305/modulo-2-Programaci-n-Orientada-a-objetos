
package test;

import ejemploinstanceof.Empleado;
import ejemploinstanceof.Gerente;



    
/*
el instanceOf nos va a servir para saber de que tipo es el objeto el cual esta
apuntando cierta variable con esto nos referimos al argumento empleado del 
metodo determinarTipo.
    
Debemos comenzar comprobando primero las clases con menor jerarquia
es decir las clases hijas, y posteriormente ir subiendo en la
comprobacion ya que si no se realiza asi, la comprobacion nos va a 
responder que si es de todos los tipos de la jerarquia de clases
del objeto el cual estemos preguntando(nos referimos si en el metodo determinarTipo
  tenemos solo if, if, if)
 
*/

public class EjemploInstanceOf {

    public static void main(String[] args) {
        Empleado empleado = new Empleado("Juan",1000);
        //determinarTipo(empleado);
        
        Gerente gerente = new Gerente("Karla",2000,"Finanzas");
        determinarTipo(gerente);
        
    }



    public static void determinarTipo(Empleado empleado) {

        if (empleado instanceof Gerente) {
            Gerente gerente = (Gerente) empleado;
            System.out.println("departamento del gerente: " + gerente.getDepartamento());
            //System.out.println(((Gerente)empleado).getDepartamento());
        } else if (empleado instanceof Empleado) {
            System.out.println("Nombre empleado: " + empleado.getNombre());

        } else if (empleado instanceof Object) {
            System.out.println("Object:" + empleado.toString());
        }

    }
   
}
