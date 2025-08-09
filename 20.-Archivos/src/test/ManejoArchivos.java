
package test;

import static utileria.Archivo.*;

public class ManejoArchivos {
    public static void main(String[] args) {
        String nombreArchivo = "c:\\pruebaJava\\archivoPrueba.txt"; 
    
     /*Creamos un archivo*/
     //crearArchivo(nombreArchivo);
     
     /* Escribir archivo*/
     //escribirArchivo(nombreArchivo);
     
     /*Leer informacion*/
     //leerArchivo(nombreArchivo);
     
     
     //anexando informacion al archivo
        anexarArchivo(nombreArchivo);
        
        //Leer informacion del archivo
        leerArchivo(nombreArchivo);
     
     
    }
    
    
}
