
package Ejercicio1;


public enum Equipo {
    BARCA("FC barcelona",1),
    REAL_MADRID("villarreal",2),
    SEVILLA("Sevilla FC",4),
    VILLARREAL("Villarreal",7);
    
    
    private String nombreClub;
    private int puestoLiga;
    
    
    private Equipo(String nombreClub, int puestoLiga){
       this.nombreClub = nombreClub;
       this.puestoLiga = puestoLiga;
       
    }
    
    public String getNombreClub(){
        return nombreClub;
    }
    
    public int getPuestoLiga(){
       return puestoLiga;
    }
    
    
}
