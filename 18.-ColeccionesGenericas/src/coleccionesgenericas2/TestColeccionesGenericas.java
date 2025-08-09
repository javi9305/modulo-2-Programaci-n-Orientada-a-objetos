
package coleccionesgenericas2;

import java.util.*;

public class TestColeccionesGenericas {
    public static void main(String[] args) {
        /*
        Objeto ArrayList que implemente la interface list
        */
        List<String>miLista = new ArrayList<>();
        
        //Una lista si guarda el orden en que se van agregando
        
        miLista.add("Lunes");
        miLista.add("Martes");
        miLista.add("Miercoles");
        miLista.add("Jueves");
        miLista.add("Viernes");
        
        String elemento = miLista.get(0);
        System.out.println("elemento = " + elemento);
        
        imprimir(miLista);
        
        
        /*
        HashSet no garantiza que se mantenga el orden conforme se van
        agregando los elementos
        */
        
        Set<String>miSet = new HashSet<>();
        miSet.add("Lunes");
        miSet.add("Martes");
        miSet.add("Miercoles");
        miSet.add("Jueves");
        miSet.add("Viernes");
        
        imprimir(miSet);
        
        Map<String, String> miMapa = new HashMap<>();
        miMapa.put("valor1", "Juan");
        miMapa.put("Valor2", "Karla");
        miMapa.put("Valor3", "Rosita");
        
        String elementoMapa = miMapa.get("Valor1");
        System.out.println("elementoMapa = " + elementoMapa);
        
        imprimir(miMapa.keySet());
        imprimir(miMapa.values());
    }
    
    
    public static void imprimir(Collection<String> coleccion){
         for (Object elemento: coleccion) {
             System.out.println("elemento = " + elemento);
        }
    
    }
    
}
