
package test1;

import conversion1.*;

public class Prueba {
    public static void main(String[] args) {
     Empleado empleado;
     
     empleado = new Escritor("Roy",5000,TipoEscritura.CLASICO);
     
     /*
     empleado.getTipoEscrituraEnTexto();
     
     la variable empleado no puede acceder a este metodo debido a que el tipo
     estamos utlizando (tipo Empleado) unicamente puede acceder a los metodos
     que tenemos en comun entre estas clases es decir entre la clase empleado, 
     entre la clase gerente o escritor.
     
     */
        System.out.println(empleado.obtenerDetalles());
     
        
        //Conversion hacia abajo para poder acceder al metodo del escritor
        Escritor escritor =(Escritor)empleado;
        System.out.println(escritor.getTipoDeEscrituraEnTexto());
        
        System.out.println(((Escritor)empleado).getTipoDeEscrituraEnTexto());
        
        
        empleado = new Gerente("Laura",6000,"sistemas");
        System.out.println(((Gerente)empleado).getDepartamento());
     
        }
        
        
    }
 

