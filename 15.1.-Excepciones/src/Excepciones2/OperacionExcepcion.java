
package Excepciones2;

/* 
La diferencia con el exception es que el compilador no nos obliga a agregar
una excepcion en la firma del metodo division de la clase aritmetica
logrando que nuestro codigo sea mas limpio.

*/
public class OperacionExcepcion extends RuntimeException {
    
    public OperacionExcepcion(String mensaje){
     super(mensaje);
    }
}
