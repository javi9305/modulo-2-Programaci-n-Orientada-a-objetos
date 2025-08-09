
package Ejercicio1;


public class Coche extends TransportePersonas {

    private String modelo;
    private String marca;
    private final int precioBaseAsiento;

    public Coche(String modelo, String marca, String numeroDePlaca, int numAsientos) {
        super(numeroDePlaca, numAsientos);
        this.modelo = modelo;
        this.marca = marca;
        precioBaseAsiento = 20;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }



    @Override
  public float calcularRenta(int numeroDeDias){
       return super.calcularRenta(numeroDeDias) + (precioBaseAsiento * numAsientos);
      
  }
    
  
    @Override
    public String toString(){
    
        return modelo + " " + marca + " " + numeroDePlaca + " " + numAsientos;
    }
    
   
    

    
}
