
package entidades;

public class AtraccionAcuatica extends Atraccion{
    private static final long serialVersionUID = 1L;
    private double profundidadMaxima;
    
    public AtraccionAcuatica(){}
    public AtraccionAcuatica(int id, String nombre, int capacidad, double costo, int año, Fabricante fabricante, double profundidadMaxima){
        
        super(id,nombre, capacidad, costo, año, fabricante);
        this.profundidadMaxima = profundidadMaxima;
        
    }
    
    public double getProfundidadMaxima(){ 
        return profundidadMaxima;
    }
    public void setProfundidadMaxima(double profundadMaxima){
        this.profundidadMaxima = profundidadMaxima;
    }
    @Override
    public String getTipo(){
        return "Acuatica";
    }
    @Override
    public String getDatoEspecifico(){
        return "Profundidad maxima:" + java.math.BigDecimal.valueOf(profundidadMaxima).stripTrailingZeros().toPlainString() + " m";
    }
    @Override
    public String toString(){
        return "Acuatica" + super.toString() + " | " + getDatoEspecifico();
    }
    
}   
