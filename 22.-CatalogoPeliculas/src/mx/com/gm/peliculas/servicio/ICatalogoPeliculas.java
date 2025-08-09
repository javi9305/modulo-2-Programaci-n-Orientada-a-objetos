//Capa de servicio o logica de negocio
//Tiene que ver mas con el uso de la aplicacion
package mx.com.gm.peliculas.servicio;


public interface ICatalogoPeliculas {
    
    String NOMBRE_RECURSO = "peliculas.txt"; 
    
    void agregarPelicula(String nombrePelicula);
    
    void listarPeliculas();
    
    void buscarPelicula(String buscar);
    
    void iniciarCatalogoPeliculas();
    
    
}
