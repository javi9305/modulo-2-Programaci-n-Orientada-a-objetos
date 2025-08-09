
package paquete1;

public class Clase1 {
    //Atributos
    public String atributoPublico = "Valor atributo publico";
    protected String atributoProtegido = "Valor atributo protegido";
    String atributoDefault = "Valor atributo default o package";
    private String atributoPrivado = "Valor atributo privado";
    
    
    //Constructores
    
    //Constructor publico
    public Clase1(){
        System.out.println("Constructor publico vacio");
    }
    
    //Constructor con argumento
    public Clase1(String texto){
        System.out.println("Constructor publico con un argumento " + texto);
    }
    
    //Constructor protected con 2 argumentos
    protected Clase1(String texto1,String texto2){
        System.out.println("Constructor protected con dos argumentos: " + texto1 + ", " + texto2);
    }
    
    //Constructor default o package
    Clase1(String texto1, String texto2, String texto3){
        System.out.println("Constructor default o package");
    }
    
    private Clase1(String texto1, String texto2, String texto3, String texto4){
        System.out.println("Constructor privado");
    }
    
    //Metodos
    
    //Metodo Publico
    public String metodoPublico(){
      return "metodo publico";
    }
    
    //Metodo Protegido
    protected String metodoProtegido(){
      return "metodo protegido";
    }
    
    //Metodo Default
    String metodoDefault(){
       return "metodo default o package";
    }
    
    //Metodo Privado
    private String metodoPrivado(){
       return "metodo privado";
    }
}
