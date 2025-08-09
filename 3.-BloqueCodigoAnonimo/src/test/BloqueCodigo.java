
package test;

import bloquescodigo.Persona;


public class BloqueCodigo {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        Persona p2 = new Persona();
        
        int idPersona = p1.getIdPersona();
        System.out.println("idPersona = " + idPersona);
        
        idPersona = p2.getIdPersona();
        System.out.println("idPersona = " + idPersona);
    }
}
