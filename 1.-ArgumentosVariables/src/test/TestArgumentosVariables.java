
package test;


public class TestArgumentosVariables {
    public static void main(String[] args) {
        
       imprimirNumeros(3,4,5);
       imprimirNumeros(1,2);
       variosParametros("juan",8,9,10);
        
        
    }
    
    /*
    varArgs debe ser el ultimo argumento del metodo en este caso int... numeros
    
    */
    private static void variosParametros(String nombre, int... numeros){
        System.out.println("nombre: " + nombre);
        imprimirNumeros(numeros);
    }
    
    
    
    
    /*
     De manera interna sera un arreglo cuando estemos dentro del metodo
     imprimirNumeros, la diferencia con el arreglo es que sabemos
     cuantos elementos tiene
  
    */
    private static void imprimirNumeros(int... numeros){
    
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("elemento: " + numeros[i]);
        }
    
    }
  
}
