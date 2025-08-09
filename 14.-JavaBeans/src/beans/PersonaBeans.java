
package beans;

import java.io.Serializable;


public class PersonaBeans implements Serializable {
    /*
    Implementa la interface serialible, esto solamente es necesario
    si vamos a mandar nuestra clase a travez de la red, ya sea que guardemos
    la clase dentro de un archivo o que la enviemos a travez de un cliente y
    un servidor o entre diferentes servidores java, de lo contrario no 
    es necesario agregar Serielizable
    
    */
    private String nombre;
    private int edad;
    
    //el javabeans obligatoriamente debe tener un contructor vacio
    public PersonaBeans(){
    }

    public PersonaBeans(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    /*
    Para que se muestre el codigo hashcode es necesario comentar el metodo
    toString
    */
    @Override
    public String toString() {
        return "PersonaBeans{" + "nombre=" + nombre + ", edad=" + edad + '}';
    }
    
    
}
