
package EjemploEnumeraciones.test;

import EjemploEnumeraciones.enumeraciones.Continentes;
import EjemploEnumeraciones.enumeraciones.Dias;


public class EjemploEnumeraciones {
    public static void main(String[] args) {
     //Valores de la enumeracion
        System.out.println("Valor 1:" + Dias.LUNES);
        System.out.println("Valor 2:" + Dias.MARTES);
        
        //utlizamos la enumeracion de paises
        System.out.println("Continente no. 4: " + Continentes.AMERICA);
        System.out.println("Accedemos al numero de paises del continente 4: " + Continentes.AMERICA.getPaises());
        
        System.out.println("Accedemos al continente 1: " + Continentes.AFRICA);
        System.out.println("No. de paises del contienente 1: " + Continentes.AFRICA.getPaises());
        
        
        
        indicarDia(Dias.DOMINGO);
        System.out.println("");
        imprimirContinentes();
    }
  
    private static void indicarDia(Dias dias){
     switch(dias){
         case LUNES:
             System.out.println("Primer dia de la semana");
             break;
         case DOMINGO:
             System.out.println("Septimo dia de la semana");
     
     }
    
    }
    
    public static void imprimirContinentes() {
        //utilizamos un forEach
        for (Continentes c : Continentes.values()) {
            System.out.println("Continente: " + c
                    + "contiene " + c.getPaises() + "paises");

        }

    }
}
