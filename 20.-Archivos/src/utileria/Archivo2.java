
package utileria;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Archivo2 {

public static void crearArchivo(String nombreArchivo){

 File archivo = new File(nombreArchivo);
 
    try {
        PrintWriter salida = new PrintWriter(archivo);
        salida.close();
        System.out.println("Se ha creado el archivo");
    } catch (FileNotFoundException ex) {
         ex.printStackTrace(System.out);
    }

}


public static void escribirArchivo(String nombreArchivo, String contenido){

    File archivo = new File(nombreArchivo);
    
    try {
        PrintWriter salida = new PrintWriter(archivo);
        salida.println(contenido);
        salida.close();
        System.out.println("se ha escrito al archivo");
    } catch (FileNotFoundException ex) {
       ex.printStackTrace(System.out);
    }


}

    public static void anexarArchivo(String nombreArchivo, String contenido){
    File archivo = new File(nombreArchivo);
    
    try {
        PrintWriter salida = new PrintWriter(new FileWriter(archivo,true));
        salida.println(contenido);
        salida.close();
        System.out.println("Se ha anexado el archivo");
    } 
    
    catch (FileNotFoundException ex) {
       ex.printStackTrace(System.out);
    }
    
    catch (IOException ex) {
       ex.printStackTrace(System.out);
    }
    
    
    }
    
    
    public static void leerArchivo(String nombreArchivo){
    
    var archivo = new File(nombreArchivo);
    
    try {
        /*
        leer informacion de un archivo, al usar buffer podemos leer lineas
        completas del archivo(almacenar caracter por caracter)
        */
        var entrada = new BufferedReader(new FileReader(archivo));
        var lectura = entrada.readLine();
        
        /*
        Mientras la variable de lectura sea diferente de null
        
        */
        
        while(lectura != null){
            System.out.println("lectura = " + lectura);
            lectura = entrada.readLine(); //vuelve a leer una nueva linea
            
        }
        entrada.close();
        
    } catch (FileNotFoundException ex) {
        ex.printStackTrace(System.out);
    } catch (IOException ex) {
        ex.printStackTrace(System.out);
    }
    
    
    
    }
}
