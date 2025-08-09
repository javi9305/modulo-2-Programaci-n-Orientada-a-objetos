
package enumeraciones2.test;

import enumeraciones2.enumeraciones.Continentes;
import enumeraciones2.enumeraciones.Dias;

public class TestEnumeraciones {
    public static void main(String[] args) {
        System.out.println("Dia 1: " + Dias.LUNES);
        indicarDiaSemana(Dias.LUNES);
        System.out.println("");
        
        System.out.println("Continente no. 4: " + Continentes.AMERICA);
        System.out.println("No. paises en el 4to continente: " + Continentes.AMERICA.getPaises());
        
        System.out.println("Contienente no.1: " + Continentes.AFRICA);
        System.out.println("No paises en el 1er continente " + Continentes.AFRICA.getPaises());
       
    }
    
    private static void indicarDiaSemana(Dias dias){
    
         switch(dias){
             case LUNES:
                 System.out.println("Primer dia de la semana");
              break;
             
             case MARTES:
                 System.out.println("Segundo dia de la semana");
         }
    
    }
}
