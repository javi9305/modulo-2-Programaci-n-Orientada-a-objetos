
package Ejercicio1;

import static Ejercicio1.Demarcacion.*;



public class test {
    public static void main(String[] args) {
        Demarcacion delantero = Demarcacion.DELANTERO; //instancia de un enum  de la clase Demarcacion
        
       // System.out.println(Demarcacion.DELANTERO.name())//otra forma;
          System.out.println(delantero.name()); //Devuelve un String con el nombre de la constante(Delantero)
          System.out.println(delantero.toString()); //Devuelve un String con el nombre de la constante(Delantero)
          System.out.println(delantero.ordinal());//Devuelve un entero con la posicion del enum segun esta declarada
          
          /*
          Compara el enum con el parametro segun el orden en el que estan declaradas las constantes.
           0 - portero
           1 - defensa
           2 - centrocampista
           3 - delantero
          
          En Java, el método compareTo de la clase Enum compara el orden de un Enum con un objeto especificado. 
          El método devuelve un número entero negativo, cero o positivo, dependiendo de si el objeto es menor, 
          igual o mayor que el objeto especificado
          
          el numero entero que regresa delantero.compareTo(Defensa) es 2 es decir que contamos desde centrocampista a defensa(DE 1 A 2).
          Se compara las posiciones de delantero y defensa por ejemplo 3>1, es verdadero porque 3 es mayor que 1 por ello
          arrojara un 2 positivo
          
          */
          System.out.println("delantero.compareTo(DEFENSA)" + delantero.compareTo(DEFENSA));
          System.out.println("delantero.compareTo(DELANTERO)" + delantero.compareTo(DELANTERO));
          
          //Recorre todas las constantes de la enumeracion
          for (Demarcacion d: Demarcacion.values()) {
              System.out.println(d.toString()+ " - ");
        }
          
          
        //INSTANCIAMOS EL ENUMERADO EQUIPO
        Equipo villarreal = Equipo.VILLARREAL;
        
        //Devuelve un string con el nombre de la constante
        System.out.println("villarreal.name(): " + villarreal.name());
        
        //Devuelve el contenido de los atributos
        System.out.println("Villarreal.getNombreClub(): " + villarreal.getNombreClub());
        System.out.println("Villarreal.getPuestoLiga(): " + villarreal.getPuestoLiga());
          
        
        
        //Instancia de futbolista
        Futbolista casillas = new Futbolista("Casillas",1,Demarcacion.PORTERO,Equipo.REAL_MADRID);
        Futbolista capdevila = new Futbolista("Capdevila",11,Demarcacion.DEFENSA,Equipo.VILLARREAL);
        Futbolista iniesta = new Futbolista("Iniesta",6,Demarcacion.CENTROCAMPISTA,Equipo.BARCA);
        Futbolista navas = new Futbolista("navas",22,Demarcacion.DELANTERO,Equipo.SEVILLA);
        
        
        System.out.println(casillas.toString());
        System.out.println(capdevila.toString());
        System.out.println(iniesta);
        System.out.println(navas);
        
        
    }
 
}
