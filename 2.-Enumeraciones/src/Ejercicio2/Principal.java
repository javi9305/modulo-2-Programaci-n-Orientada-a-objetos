
package Ejercicio2;


public class Principal {
    public static void main(String[] args) {
        System.out.println("Tenemos la fruta: " + Frutas.FRESA);
        System.out.println("Tenemos la fruta: " + Frutas.MELON);
        
        indicarFruta(Frutas.FRESA);
        System.out.println("");
        
       imprimirFrutas();
       
        
      
    }
    
      private static void indicarFruta(Frutas frutas){
        
          switch(frutas){
          
              case MANDARINA:
                  System.out.println("Esta fruta es una mandarina");
                  break;
              case FRESA:
                  System.out.println("Esta fruta es una fresa");
                  break;
          }
        
        }
      
      public static void imprimirFrutas(){
       
          for(Frutas f : Frutas.values()){
            System.out.println("la fruta: " + f + " contiene: " + f.getCantidad() + " unidades ");
        
        }
     
      }
      
      
}
