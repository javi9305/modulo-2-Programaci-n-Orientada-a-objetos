
package bloquecodigo2;


public class Persona {
    //Bloques dei nicializacion se mandan a llamar antes del constructor
    private final int idPersona;
    private static int contadorPersonas;
    
    //Bloque de inicializacion estatico
    static{
        System.out.println("Ejecucion del bloque estatico");
        ++Persona.contadorPersonas;
        //idPersona = 10; contexto estatico no puede acceder al contexto dinamico
        
    }
    
    
    //Bloque de inicializacion no estatico
    {
     
        System.out.println("Ejecucion del bloque no estatico");
        this.idPersona = Persona.contadorPersonas++;
  }
    
    //Constructor
    public Persona(){
        System.out.println("Ejecucion del constructor");
    }
    
    public int getIdPersona(){
      return idPersona;
    }

    @Override
    public String toString() {
        return "idPersona:" + idPersona ;
    }
    
    
    
}
