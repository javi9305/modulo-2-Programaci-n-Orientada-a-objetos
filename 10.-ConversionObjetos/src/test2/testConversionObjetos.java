
package test2;
import conversion2.*;

public class testConversionObjetos {
    public static void main(String[] args) {
        Empleado empleado;
        
        /*
         En vez de crea un objeto de la misma clase, creamos un objeto de
         la clase hija.
        
         Asignamos referencias de objetos de clases hijas hacia tipo de la clase padre.
        */
        empleado = new Escritor("Juan",5000,TipoEscritura.CLASICO);
        System.out.println("empleado = " + empleado);
        
        /*
        con la variable empleado de la clase padre podemos mandar a llamar
        informacion de la clase hija o de la clase padre es decir que se
        mandara a llamar los metodos que se tengan en comun entre las 2 clases
        y dependiendo del objeto que este apuntando en memoria(empleado apunta a un
        objeto de la clase Escritor) entonces se ejecuta el metodo en comun de las clases
        tomando prioridad el metodo de la clase hija, el metodo que se manda a 
        llamar es de la clase hija.
        
        nota: el compilador no sabe el metodo que se ejecuta
        */
        
        
        System.out.println("empleado = " + empleado.obtenerDetalles());
        
        
        /*
        
        No se puede acceder al metodo getTipoEscritura de la clase escritor,
        ya que no es un metodo comun es decir que este metodo no se encuentra
        en la clase empleado, no se puede mandar a llamar un metodo desde el tipo empleado.
        
        empleado.getTipoEscritura();
        */
        
        /*
        con la conversion de tipo podemos acceder a los metodos no comunes.
        
        Dowcasting
        
        - Sintaxis que convierte a un tipo de la clase padre(Empleado)
        a un tipo de la clase hija(Escritor)
        - estamos conviertiendo una referencia de tipo padre(Empleado) hacia
          un tipo hijo(Escritor)
        
        ((Escritor)empleado).getTipoEscritura();   //1°forma
        
        */
        
        //2° forma
        Escritor escritor =(Escritor)empleado;
        escritor.getTipoEscritura();
        
        /*
        
        upcasting
        si queremos asignar una variable de tipo hija hacia una variable de tipo padre
       
        No es necesario hacer una conversion explicita como esta:
        Empleado empleado2 = (Empleado)escritor;
        */
        Empleado empleado2 = escritor;
        System.out.println("empleado = " + empleado2.obtenerDetalles());
        
    }
}
