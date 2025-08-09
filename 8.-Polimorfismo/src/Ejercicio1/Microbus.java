
package Ejercicio1;


public class Microbus extends TransportePersonas {

    public Microbus(String numeroDePlaca, int numAsientos) {
        super(numeroDePlaca, numAsientos);
    }

    @Override
    public float calcularRenta(int numeroDeDias){
     return super.calcularRenta(numeroDeDias) + (30 * numAsientos);
    }
   
}
