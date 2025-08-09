
package Ejercicio1;


public class Camion extends TransporteCargas {
 
    private float PMA;
    private String marca;

    public Camion(String marca, String numeroDePlaca, float PMA) {
        super(numeroDePlaca);
        this.PMA = PMA;
        this.marca = marca;
    }

    public float getPMA() {
        return PMA;
    }

    public void setPMA(int PMA) {
        this.PMA = PMA;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    
 
    @Override
    public float calcularRenta(int numeroDeDias){
     
        return super.calcularRenta(numeroDeDias) + (30 * PMA);
    }
    
    
    @Override
   public String toString(){
    
        return marca + " " + numeroDePlaca + " " + PMA;
    }  
    
    
}
