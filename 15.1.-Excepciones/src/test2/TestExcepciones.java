
package test2;
import static Aritmetica2.Aritmetica.division;

public class TestExcepciones {
    public static void main(String[] args) {
        int resultado = 0;
        resultado = division(10,0);
        System.out.println("resultado = " + resultado);
    }
  
}
