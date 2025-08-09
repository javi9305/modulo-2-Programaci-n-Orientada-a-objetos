
package bloquescodigo;


public class Persona {
    private final int idPersona;
    private static int contadorPersonas;
    
    /*
    Bloque de codigo static o bloque de inicializacion estatico
    
    - la palabra static se asocia con la clase.
    
    - Este bloque nos va a permitir inicializar atributos estaticos de la clase,
      asi como tambien mandar a llamar metodos estaticos.
    
    - Este bloque de codigo se va a ejecutar solamente al cargar esta clase
      en memoria, asi que una vez que se carga la clase en memoria, ya no se
      va a poder mandar a llamar o a ejecutar este bloque de codigo.
    */
    
    static{
      //Inicializacion del atributo estatico
      contadorPersonas = 10;
      
      //idPersona = 2; //No podemos utilizar variables No estaticas dentro del bloque static
        System.out.println("Ejecucion bloque estatico");
      
    }
    
    
    
    //Bloque NO ESTATICO se ejecuta antes del constructor de la clase
    
    {
        //Se va a copiar a cada uno de los objetos que se creen.
        System.out.println("Ejecucion bloque No estatico");
        this.idPersona = ++contadorPersonas;
    }
    
    public Persona(){
        System.out.println("Ejecucion del constructor");
    }
    
    public int getIdPersona(){
      return this.idPersona;
    }
    
}
