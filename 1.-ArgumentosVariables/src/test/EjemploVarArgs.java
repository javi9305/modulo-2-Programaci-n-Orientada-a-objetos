
package test;


public class EjemploVarArgs {
    public static void main(String[] args) {
        /*
        Imprimimos varios numeros
        los argumentos variables nos permite enviar cualquier
        cantidad de numeros sin especificar el largo de los elementos.
        
        */
        imprimirNumeros(15,1,3,4,5,76,5);
        
        /*
         el tipo var arg debe ser el ultimo parametro cuando son varios
         tipos de datos.
        */
        variosParametros("Juan",true,14,2,5);
    }
    
    
    /*
    Esto, va a construir un arreglo tipo entero
    sin especificar la cantidad de elementos
    que va a recibir.
    */
    private static void imprimirNumeros(int... numeros){
     //Recorremos cada elemento del arreglo
        for (int i = 0; i < numeros.length; i++) {
            int elemento = numeros[i];
            System.out.println("elemento: " + elemento);
        }
    }
    
    
    private static void variosParametros(String nombre,boolean bandera, int... numeros){
    
        System.out.println("nombre: " + nombre);
        System.out.println("bandera: " + bandera);
    
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("elemento: " + numeros[i]);
        }
    }
    
    
}
