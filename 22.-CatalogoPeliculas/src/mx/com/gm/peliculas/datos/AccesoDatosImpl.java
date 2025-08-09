
package mx.com.gm.peliculas.datos;

import java.io.*;
import java.util.*;
import mx.com.gm.peliculas.domain.Pelicula;
import mx.com.gm.peliculas.excepciones.*;



public class AccesoDatosImpl implements IAccesoDatos {
   /*
    Debido a que es la primera vez que se esta agregando comportamiento
    a los metodos abstractos definidos en la interfaz
    se le conoce como implementacion
    */
    @Override
    /*
    public boolean existe(String nombreRecurso) throws AccesoDatosEx
    
    Realmente no se esta mandando ninguna excepcion por eso
    se elimina throws AccesoDatosEx de la firma del metodo
    */
    public boolean existe(String nombreRecurso){
       File archivo = new File(nombreRecurso);
       return archivo.exists();
    }

    @Override
    public List<Pelicula> listar(String nombreRecurso) throws LecturaDatosEx {
        var archivo = new File(nombreRecurso);
        List<Pelicula> peliculas = new ArrayList<>();
        try {
            var entrada = new BufferedReader(new FileReader(archivo));
            String linea = null;
            linea = entrada.readLine();
            
            while(linea != null){
             var pelicula = new Pelicula(linea);
             peliculas.add(pelicula);
             linea = entrada.readLine();
            }
            entrada.close();
            
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            /*
             No estamos lanzando una excepcion del api de java, sino que
             ya estamos usando nuestras propias excepciones
            */
            throw new LecturaDatosEx("Excepcion al listar peliculas" + ex.getMessage());
        } catch (IOException ex) {
             ex.printStackTrace();
            throw new LecturaDatosEx("Excepcion al listar peliculas" + ex.getMessage());
            
        }
        
        return peliculas;
    }

    @Override
    public void escribir(Pelicula pelicula, String nombreRecurso, boolean anexar) throws EscrituraDatosEx {
      var archivo = new File(nombreRecurso);
      
        try {
            var salida = new PrintWriter(new FileWriter(archivo,anexar));
            /*
            Si estamos en la consola estandar de manera automatica se manda
            a llamar el metodo toString, como esto no es la salida
            estandar directamente, aqui si tenemos que mandar a llamar
            el metodo toString
            
            */
            salida.println(pelicula.toString());
            salida.close();
            System.out.println("Se ha escrito informacion al archivo: " + pelicula);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
            throw new EscrituraDatosEx("Excepcion al escribir peliculas" + ex.getMessage());
        }
    }

    @Override
    public String buscar(String nombreRecurso, String buscar) throws LecturaDatosEx {
       //Objeto de tipo File
       var archivo = new File(nombreRecurso); 
       String resultado = null;
        try {
            var entrada = new BufferedReader(new FileReader(archivo));
            String linea = null;
            linea = entrada.readLine();
            var indice = 1; //indice de la linea
            
            //mientras que la linea sea diferente de null, va a buscar
            while(linea!=null){
                //Si buscar es diferente de null y buscar es igual a la linea
               if(buscar != null && buscar.equalsIgnoreCase(linea)){
                    //Se guarda el resultado en una cadena 
                    resultado = "Pelicula " + linea + "encontrada en el indice " + indice;
                     
                    break;//Cuando encuentre la linea a buscar, se rompera el ciclo, para que ya no continue buscando
               }
               linea = entrada.readLine(); //leera una nueva linea
               indice++; //incrementa el indice de 1 en 1
            }
            entrada.close();
            //Excepciones
        } catch (FileNotFoundException ex) {
             ex.printStackTrace();
            throw new LecturaDatosEx("Excepcion al buscar peliculas" + ex.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace();
            throw new LecturaDatosEx("Excepcion al buscar peliculas" + ex.getMessage());
        }
       return resultado;
    }

    @Override
    public void crear(String nombreRecurso) throws AccesoDatosEx {
         var archivo = new File(nombreRecurso);
        try {
            /*
             Debemos envolver la clase File, en la clase FileWriter
            */
            var salida = new PrintWriter(new FileWriter(archivo));
            salida.close();
            System.out.println("Se ha creado el archivo");
        } catch (IOException ex) {
            ex.printStackTrace();
            throw new AccesoDatosEx("Excepcion al crear archivo" + ex.getMessage());
        }
    }

    @Override
    /*
    En este caso no se esta arrojando ninguna excepcion por eso limitamos
    el throws AccesoDatosEx, de cualquier forma nuestra interface IAccesoDatos
    sigue manteniendo la posible excepcion
    
    public void borrar(String nombreRecurso) throws AccesoDatosEx
    
    */
    public void borrar(String nombreRecurso) {
        var archivo = new File(nombreRecurso);
        
        if(archivo.exists())
            archivo.delete();
          System.out.println("Se ha borrado el archivo");
    }
    
}
