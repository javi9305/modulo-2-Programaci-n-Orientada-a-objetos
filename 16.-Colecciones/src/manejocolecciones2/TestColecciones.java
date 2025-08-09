
package manejocolecciones2;

import java.util.*;

public class TestColecciones {
    public static void main(String[] args) {
        /*
        Objeto arraylist que implmente la interface list
        */
        List miLista = new ArrayList();
        
        //Una lista si guarda el orden en que se van agregando
        miLista.add("Lunes");
        miLista.add("Martes");
        miLista.add("Miercoles");
        miLista.add("Jueves");
        miLista.add("Viernes");
        
        /*
         Pasamos la implementacion de la lista que se ha creado
        */
        imprimir(miLista);
        
        /*
         Se usa solo para imprimir una lista
        
        for(Objetc elemento: miLista){
         System.out.println("elemento = " + elemento);
        }
       
        */
        
        
        /*
        En java a partir de la version 8 usamos el concepto lamda o funcion flecha
        
        el metodo forEach recibira una funcion lamda, lo que significa es que
        definimos nuestro elemento, definimos nuestra variable (como el for each normal)
        que va a recibir cada uno de los valores de nuestra lista.
        
        posteriormente al simbolo flecha tenemos el cuerpo de la funcion,
        de manera automatica la variable elemento sera del tipo que sea la coleccion,
        en este caso la coleccion no esta indicando el tipo, por lo tanto todos
        los elementos que maneja de manera interna son elementos de tipo Object.
        
        miLista.forEach(elemento -> {
         System.out.println("elemento = " + elemento);
        });
        
        */
        
        /*
        HashSet no garantiza que se mantenga el orden conforme se van
        agregando los elementos
        */
        
        Set miSet = new HashSet();
        miSet.add("Lunes");
        miSet.add("Martes");
        miSet.add("Miercoles");
        miSet.add("Jueves");
        miSet.add("Viernes");
        
        /*
        Ventajas de utilizar una interfaz padre(Collection) para las interfaces hijas(list y set)
        ambas utilizan el metodo add pero este metodo add no esta definido en ninguna de estas
        interfaces, esta definido add en la interfaz collection y las interfaces set y list
        heredan este metodo add y posteriormente las clases que implementan las interfacez
        deben agregar la implementacion del metodo add, tanto la clase
        HashSet y ArrayList implementan el metodo add.
        */
        
        
        
        //HashMap
        Map miMapa = new HashMap();
        miMapa.put("Valor1", "Juan");
        miMapa.put("valor2", "Karla");
        miMapa.put("Valor3", "rosita");
        
        String elemento = (String) miMapa.get("valor1");
        System.out.println("elemento = " + elemento);
        
        imprimir(miMapa.keySet());
        imprimir(miMapa.values());
        
        
    }
    
    public static void imprimir(Collection coleccion){
        for (Object elemento: coleccion) {
            System.out.println("elemento = " + elemento);
        }
       
    }
    
    
}
