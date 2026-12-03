package entidades;
import java.io.Serializable;

public class Fabricante implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String razonSocial, paisOrigen, email;
    private int anioFundacion;

    public Fabricante() { }
    public Fabricante(int id, String razonSocial, String paisOrigen, int anioFundacion, String email) {
        this.id = id; this.razonSocial = razonSocial; this.paisOrigen = paisOrigen; this.anioFundacion = anioFundacion; this.email = email;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }
    public int getAnioFundacion() { return anioFundacion; }
    public void setAnioFundacion(int anioFundacion) { this.anioFundacion = anioFundacion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    @Override public boolean equals(Object o) { return o instanceof Fabricante && ((Fabricante) o).id == id; }
    @Override public int hashCode() { return Integer.hashCode(id); }
    @Override public String toString() { return razonSocial + " (" + paisOrigen + ")"; }
}

