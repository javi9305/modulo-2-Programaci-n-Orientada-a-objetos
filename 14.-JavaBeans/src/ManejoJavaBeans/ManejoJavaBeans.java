
package ManejoJavaBeans;

import beans.PersonaBeans;


public class ManejoJavaBeans {
    public static void main(String[] args) {
        PersonaBeans bean = new PersonaBeans();
        bean.setNombre("Juan");
        bean.setEdad(34);
        
        System.out.println("Nombre = " + bean.getNombre());
        System.out.println("Edad = " + bean.getEdad());
        
        PersonaBeans bean2  = new PersonaBeans("Karla",23);
        System.out.println(bean2);//imprime el codigo hashcode: 6b884d57
        
        /*
        se puede sobreescribir el metodo toString para que no imprima el codigo
        hashcode, aunque no sea necesario para el javabeans
        */
    }
}
