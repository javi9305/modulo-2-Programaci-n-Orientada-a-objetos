
package Ejercicio1;


public class Vehiculo {
    protected String numeroDePlaca;
    protected int precioBase;

    public Vehiculo(String numeroDePlaca) {
        this.numeroDePlaca = numeroDePlaca;
        this.precioBase = 500;
        
    }

    public String getNumeroDePlaca() {
        return numeroDePlaca;
    }

    public void setNumeroDePlaca(String numeroDePlaca) {
        this.numeroDePlaca = numeroDePlaca;
    }

   
    public float calcularRenta(int numeroDeDias){
      return precioBase * numeroDeDias;
        
    }
    
}
