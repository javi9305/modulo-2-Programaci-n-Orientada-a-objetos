
package manejointerfaces2;

import datos2.*;
public class TestInterfaces {
    public static void main(String[] args) {
        /*
        Esto lo vamos a hacer asi porque en la programaicon orientada a objetos
        uno de los objetivos es hacer codigo lo mas generico posible, asi que
        el uso de interfaces va a permitir lograr este objetivo.
        
        Hacer metodos mas genericos recibiendo tipo interfaces y estos tipos
        interfaces pueden apuntar a objetos que hayan implementado esta interface.
        */
        
        /*
        IAccesoDatos datos = new IAccesoDatos(); no es posible ya que marca error
        
        estamos apuntando a un objeto que implementa una interface
        podemos asignar un objeto que implementa una interface al tipo de la 
        interface que esta implementando
        */
        
        IAccesoDatos datos = new ImplementacionMysql();
        
        //Polimorfismo
        datos.listar();
        imprimir(datos);
        
        datos = new ImplementacionOracle();
        datos.listar();
        
        imprimir(datos);
        
    }
    
    public static void imprimir(IAccesoDatos datos){
      
        datos.listar();
    }
}
