
package manejocolecciones;

import java.util.*;

public class ManejoColecciones {
    public static void main(String[] args) {
        /*
         List es una interface
        
         debido a que no podemos crear objetos de tipo interface, entonces
         tenemos que usar una clase que implmente esta interface
        
        */
        
        /*
        Arraylist permite ir agregando elementos de manera dinamica
        a una lista
        
        LIST
        
        */
        List miLista = new ArrayList();
        miLista.add(1);
        miLista.add(2);
        miLista.add(3);
        
        //elemento repetido
        miLista.add(3);
        imprimir(miLista);
        
        //SET
        
        Set miSet = new HashSet();
        miSet.add(100);
        miSet.add(200);
        miSet.add(300);
        
        //elemento repetido no se agrega
        miSet.add(300);
        imprimir(miSet);
        
        //MAP
        Map miMapa = new HashMap();
        //llave, valor
        miMapa.put("valor1", "juan");
        miMapa.put("valor2", "Karla");
        miMapa.put("Valor3", "Carlos");
        
        /*
        elemento duplicado, sustituye al valor agregado anteriormente en este
        caso carlos
        */
        
        miMapa.put("Valor3", "Rosario");
        
        /*
         No se puede mandar a imprimir directamente este mapa, sino debemos
         especificar que queremos imprimir, ya sea las llaves, o los valores
         asociados a las llaves
        
         no respeta el orden en que fuimos agregando los elementos
        
        */
        
        
        //imprimir las llaves
        /*
        el metodo keySet nos va a regresar un set de cada
        una de las llaves que hemos agregado a este 
        mapa.
        */
        imprimir(miMapa.keySet());
        
        //Imprimir valores asociados
        imprimir(miMapa.values());
        
        //Imprime un solo valor asociado
        System.out.println(miMapa.get("Valor3"));
        
    }
    
    /*
    Collection es la clase padre de todos los tipos interfaces que 
    vamos a utilizar
    */
    private static void imprimir(Collection coleccion){
    
        //la clase Colecction por default almacena tipo Object
     for(Object elemento : coleccion){
         System.out.println("elemento: " + elemento);
     }
        System.out.println("");
    }
    
    
}
