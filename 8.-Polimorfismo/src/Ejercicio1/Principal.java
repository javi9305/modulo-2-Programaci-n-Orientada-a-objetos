
package Ejercicio1;

/*
- Se necesita desarrollar un programa en java que permita calcular los precios de renta de una empresa
  de alquiler de vehiculos.

- Cada vehiculo se identifica de manera unica por su numero de placa. la empresa renta diferentes
  tipos de vehiculos, tanto para transporte de personas como de carga.

- Los vehiculos alquilados por la empresa son coches, microbuses, camionetas de carga y camiones. 
  el precio base de alquiler de cualquier vehiculo se calcula a razon de $500.00 pesos diarios.

- En el caso de alquiler de un coche, al precio base se le suma la cantidad de $20.00 pesos
  por numero de asientos.

- El alquiler de microbuses es igual al de los coches, solo que se añade una cantidad de
  $30.00 pesos por numero de asientos independientemente de los dias de alquiler.

- El precio de los camiones de carga es el precio base mas $30.00 x pma(pma es el peso maximo autorizado en toneladas).

- En el caso de las camionetas, al precio base se le suma un precio fijo de $550.00 pesos independientemente
 de los dias de alquiler.




*/

public class Principal {
    public static void main(String[] args) {
        
       Vehiculo [] listaVehiculos = new Vehiculo[6];
       
       listaVehiculos[0] = new Coche("HONDA","CIVIC","123-V45",4);
       listaVehiculos[1] = new Coche("JEEP","RENEGADE","989-XYZ",4);
       listaVehiculos[2] = new Camioneta("KOLEOS","RENAULT","773-BN5");
       listaVehiculos[3] = new Camioneta("X7","BMW","993-VPT");
       listaVehiculos[4] = new Camion("Freightliner","989-XYZ",2.8f);
       listaVehiculos[5] = new Camion("KENWORTH","101-X5Z",3.4f);
        
        imprimir(listaVehiculos);
 
        
        
        
    }
    
    
    public static void imprimir(Vehiculo [] listaVehiculos){
    
            for (Vehiculo listaVehiculo : listaVehiculos) {
            System.out.println("=== Datos del vehiculo ===");
            System.out.println(listaVehiculo);
            System.out.println("Renta por un dia: " + listaVehiculo.calcularRenta(1));
        }
    
    
    }
    
    
   
    
}
