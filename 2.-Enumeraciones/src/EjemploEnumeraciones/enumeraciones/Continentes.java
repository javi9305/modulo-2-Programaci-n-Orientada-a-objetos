
package EjemploEnumeraciones.enumeraciones;

public enum Continentes {
    /*
    
    A diferencia de la enumeracion de dias, la cual unicamente usamos
    valores simples como en este caso cadenas(LUNES,MARTES ETC) que terminan siendo
    constantes de la enumeracion.
    
    En este caso vamos a asociar el numero de paises que contiene
    cada continente.
    
    Aqui es como si definieramos un nuevo tipo, estamos definiendo
    el tipo enumeracion de continentes, asi que para poder pasar
    valores ha este tipo que estamos definiendo, terminamos la enumeracion con
    punto y coma ya que son los valores de la enumeracion que estamos utlizando.
    */
    AFRICA(53),
    EUROPA(46),
    ASIA(44),
    AMERICA(34),
    OCEANIA(14);
    
    //Atributo de paises
    private final int paises;
    
    //Constructor de cada elemento de la enumeracion
    Continentes(int paises){
     this.paises = paises;
    }
    
    public int getPaises(){
      return this.paises;
    }
    
}
