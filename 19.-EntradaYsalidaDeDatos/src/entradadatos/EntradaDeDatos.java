
package entradadatos;

import java.io.*;

public class EntradaDeDatos {
    public static void main(String[] args) {
        String captura;
        /*
         el inputStreamReader puede leer informacion de la consola, pero
         esta clase solo puede leer caracter por caracter, no puede leer
         una linea completa.
        */
        
        /*
        System.in -> referencia a la consola estandar
        */
        InputStreamReader input = new InputStreamReader(System.in);
        
        //Declaramos una variable de tipo BufferedReader para leer una linea completa
         BufferedReader brInput = new BufferedReader(input);
         
         System.out.println("Introduce un dato");
         
        try {
            /*
            Para que se pueda leer la linea completa, esta
            linea podria arrojar una excepcion
            
            */
            captura = brInput.readLine();
            System.out.println("Dato introducido: " + captura);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    }
}
