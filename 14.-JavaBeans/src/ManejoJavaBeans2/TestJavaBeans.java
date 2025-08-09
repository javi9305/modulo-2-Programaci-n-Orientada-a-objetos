
package ManejoJavaBeans2;

import beans2.PersonaBean;
public class TestJavaBeans {
    public static void main(String[] args) {
        PersonaBean personaBean = new PersonaBean();
        personaBean.setNombre("Juan");
        personaBean.setApellido("perez");
        
        System.out.println("personaBean = " + personaBean);
        
        //Imprimir valores de manera individual
        System.out.println("Persona nombre: " + personaBean.getNombre());
        System.out.println("Persona apellido: " + personaBean.getApellido());
        
    }
}

/*
En esta leccion vimos como definir una clase que se considera javaBeans,
cuales son sus caracteristicas y tambien como utlizar esta clase. asi como
esta este codigo lo van a utilizar las tecnologias mas avanzadas por lo
tanto es necesario tener el constructor vacio, tener los metodos get y set
de cada atributo y ademas la clase PersonaBean debe ser serializable ya que
si por alguna razon el objeto creado es necesario transferirlo en la red
de un servidor hacia otro servidor entonces se aplica el concepto de serializacion,
este concepto significa que estamos conviertiendo nuestro objeto
a 0 y 1 es decir que se convierte a 0 y 1 y cuando se recibe este objeto
del otro lado del servidor, entonces se aplica el concepto que se conoce
como deserializacion, se convierten los valores a 0 y 1 y se vuelve a 
contruir el objeto y por ello es necesario que nuestras clases implmenten
la interfaz de seriable, este proceso lo hara de manera automatica el
servidor de aplicaciones java que estemos usando.

se busca que el objeto se pueda transferir de manera auotmatica.


*/