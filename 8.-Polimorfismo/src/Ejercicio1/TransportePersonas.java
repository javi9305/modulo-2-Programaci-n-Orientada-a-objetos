
package Ejercicio1;


public class TransportePersonas extends Vehiculo {
    protected int numAsientos;

    public TransportePersonas(String numeroDePlaca, int numAsientos) {
        super(numeroDePlaca);
        this.numAsientos = numAsientos;
    }

    public int getNumAsientos() {
        return numAsientos;
    }

    public void setNumAsientos(int numAsientos) {
        this.numAsientos = numAsientos;
    }
    
    
    
    
    
}
