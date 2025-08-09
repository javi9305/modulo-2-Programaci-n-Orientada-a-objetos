
package domain;

/*
No se puede crear instancia de figura geometrica

la clase figuraGeometrica no sabemos de que tipo es, por lo tanto
necesitamos de clases hijas como la clase circulo, triangulo y rectangulo
para saber que tipo de figura geometrica es.

la clase figura geometrica no la podemos utilizar directamente
pero las clases hijas son las que van a definir que tipo
de figura geometrica es la que se va a utilizar.



*/

public abstract class FiguraGeometrica {
    /*
     Solo las clases hijas pueden saber de que tipo de figura son.
    */
    protected String tipoFigura;
    
    protected FiguraGeometrica(String tipoFigura){
      this.tipoFigura = tipoFigura;
    }
    
    /*
     la clase padre no define el comportamiento sino que las clases hijas
    se van a encargar de definir este comportamiento
    */
    
    public abstract void dibujar();

    public String getTipoFigura() {
        return tipoFigura;
    }

    public void setTipoFigura(String tipoFigura) {
        this.tipoFigura = tipoFigura;
    }

    @Override
    public String toString() {
        return "FiguraGeometrica{" + "tipoFigura=" + tipoFigura + '}';
    }
    
    
}
