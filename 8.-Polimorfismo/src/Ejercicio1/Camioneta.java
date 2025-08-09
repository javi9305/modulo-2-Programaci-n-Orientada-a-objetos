
package Ejercicio1;


public class Camioneta extends TransporteCargas {
    private String modelo;
    private String marca;

    public Camioneta(String modelo, String marca, String numeroDePlaca) {
        super(numeroDePlaca);
        this.modelo = modelo;
        this.marca = marca;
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
       return super.calcularRenta(numeroDeDias) + 500;
    }
    
    @Override
      public String toString(){
    
        return modelo + " " + marca + " " + numeroDePlaca;
    }
}
