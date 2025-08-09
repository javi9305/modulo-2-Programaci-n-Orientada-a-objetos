
package utileria;

/*
inputout significa io
*/
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Archivo {
    
    public static void crearArchivo(String nombreArchivo){
     File archivo = new File(nombreArchivo);
     
     /*
     Para poder crear este archivo creamos un objeto PrintWriter,
     sin embargo crear este objeto PrintWriter puede arrojar una excepcion
     (usamos try - catch).
     
     Se crear el objeto PrintWriter para poder escribir informacion hacia
     el disco duro.
     
     
     */
        try {
            PrintWriter salida = new PrintWriter(archivo);
            /*
            Cuando llamamos el metodo close, es cuando realmente
            se crea el archivo en el disco duro
            */
            salida.close();
            System.out.println("El archivo se ha creado correctamente");
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        }
    }
    
    
    public static void escribirArchivo(String nombreArchivo){
      File archivo = new File(nombreArchivo);
      
        try {
            PrintWriter salida = new PrintWriter(archivo);
            //creamos el contenido
            String contenido = "Contenido a escribir en el archivo";
            /*
            estamos mandando a escribir informacion al archivo
            utilizando el metodo println
            */
            salida.println(contenido);
            /*
             salto de linea
            */
            salida.println();
            
            salida.println("Fin de escritura");
            
            /*
             si no se cierra el flujo, entonces no se guarda la
             informacion en el archivo
            */
            salida.close();
            System.out.println("Se ha escrito correctamente al archivo");
            
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        }
      
    
    }
    
    
    
    public static void leerArchivo(String nombreArchivo){
     File archivo = new File(nombreArchivo);
     
        try {
            /*
            leer informacion del archivo, con el metodo buffer para poder leer
            lineas completas y no caracter por caracter
            */
            BufferedReader entrada = new BufferedReader(new FileReader(archivo));
            String lectura = entrada.readLine();
            
            /*
            si queremos leer mas de una linea usamos el ciclo while,
            mientras sea diferente de null, seguiremos imprimiendo informacion
            del archivo en consola, y cuando ya no tenga mas informaicon que leer,
            que sea la ultima linea de nuestro archivo, entonces terminara
            el ciclo while
            
            */
            while(lectura!=null){
                System.out.println(lectura);
                //volvemos a leer informacion del archivo
                lectura = entrada.readLine();
            }
            
            entrada.close();
        
        } catch (FileNotFoundException ex) {
           ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    
    
    }
    
    public static void anexarArchivo(String nombreArchivo){
        
        File archivo = new File(nombreArchivo);
       
        try {
            /*
            En lugar de pasarle el objeto de tipo File(archivo), lo que
            haremos es crear un nuevo objeto de tipo FileWriter, le
            pasamos el nombre del archivo que es un objeto de tipo file
            y ademas vamos a indicar que vamos agregar informacion
            a este archivo.
            
            usaremos este constructor el cual tiene otro parametro,
            el parametro de appened, que es un tipo booleano, si colocamos
            el valor de true, entonces toda la informacion que agreguemos
            a este archivo, se va a anexar al archivo existente.
            
            Escribimos true para qe en vez de que se sobreescriba el 
            archivo, se anexe a la informacion ya existente del archivo.
            
            */
            PrintWriter salida = new PrintWriter(new FileWriter(archivo,true));
            String contenido = "anexando informacion al archivo";
            salida.println(contenido);
            salida.println(); //salto de linea en archivo
            salida.println("Fin de anexar");
            salida.close();
            System.out.println("Se ha anexado informacion al archivo");
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
            
          
          
        } 
        
        
    
}
