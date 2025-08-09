
package test;


public class Ejercicio1 {
    public static void main(String[] args) {
        imprimirPrecios(13.23,14.17,15.45);
        imprimirOtros(1,"Jabon",true,13.23,14.17);
    }
    
    
    public static void imprimirPrecios(double... precios){
   
        //Recorrido
        for (int i = 0; i < precios.length; i++) {
            System.out.println(precios[i]);
        }
    }
    
    
    public static void imprimirOtros(int id,String nombre,boolean estado,double... precios){
        System.out.println("id: " + id);
        System.out.println("nombre: " + nombre);
        System.out.println("estado: " + estado);
        
        imprimirPrecios(precios);
    
    }
 
}
