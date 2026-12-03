package entidades;

public class AtraccionMecanica extends Atraccion{
    public static final long serialVersionUID = 1L;
    private double velocidadMaxima;
    
    public AtraccionMecanica(){
        
    }
    public AtraccionMecanica(int id, String nombre, int capacidad, double costo, int año, Fabricante fabricante, double velocidadMaxima){
        
        super(id,nombre, capacidad, costo, año, fabricante);
        this.velocidadMaxima = velocidadMaxima;
    }
    
    public double getVelocidadMaxima(){
        return velocidadMaxima;
    }
    public void setVelocidadMaxima(double velocidadMaxima){
        this.velocidadMaxima = velocidadMaxima;
    }
    
    @Override
    public String getTipo(){
        return "Mecanica";
    }
    @Override
    public String getDatoEspecifico(){
        return "velocidad maxima:" + java.math.BigDecimal.valueOf(velocidadMaxima).stripTrailingZeros().toPlainString() + " km/h"; 
    }
    @Override
    public String toString(){
        return "Mecanica" + super.toString() + " | " + getDatoEspecifico();
    }
    
}
