
package coleccionesgenericas;

import java.util.*;

public class ColeccionesGenericas {
    public static void main(String[] args) {
        /*
        A diferencia de las colecciones anteriores donde los elementos
        que se almacenaban eran de tipo Object, en este caso no vamos
        a permitir almacenar tipos Object sino vamos a especificar
        el tipo que debe almacenar la coleccion
        
        */
        
        List<String> miLista = new ArrayList();
        miLista.add("Juan");
        miLista.add("Karla");
        miLista.add("juan");
        
        imprimir(miLista);
        
        
        //Set
        Set<String> miSet = new HashSet();
        miSet.add("100");
        miSet.add("200");
        miSet.add("200");
        
        imprimir(miSet);
        
        //Va a ser de tipo String, tanto la llave, como los valores asociados
        Map<String,String> miMapa = new HashMap();
        miMapa.put("1", "Juan");
        miMapa.put("2", "Karla");
        miMapa.put("3", "Carlos");
        miMapa.put("3", "Rosario");
        
        imprimir(miMapa.keySet());
        imprimir(miMapa.values());
        
        System.out.println(miMapa.get("3"));
        
    }
    
    private static void imprimir(Collection<String> col){
     for(String elemento: col){
         System.out.println("Elemento: " + elemento);
     }
     
        System.out.println("");
    }
    
}
