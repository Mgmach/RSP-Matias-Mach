package entidades;
import java.io.Serializable;
import java.util.Locale;

public abstract class Atraccion implements Serializable {
    private static final long serialVersionUID = 1L;
    private int idAtraccion;
    private String nombre;
    private int capacidadMaxima;
    private double costoMantenimiento;
    private int anioInstalacion;
    private Fabricante fabricante;

    public Atraccion() { }
    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimiento, int anioInstalacion, Fabricante fabricante) {
        this.idAtraccion = idAtraccion; this.nombre = nombre; this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimiento = costoMantenimiento; this.anioInstalacion = anioInstalacion; this.fabricante = fabricante;
    }
    public int getIdAtraccion() { return idAtraccion; }
    public void setIdAtraccion(int idAtraccion) { this.idAtraccion = idAtraccion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public void setCapacidadMaxima(int capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
    public double getCostoMantenimiento() { return costoMantenimiento; }
    public void setCostoMantenimiento(double costoMantenimiento) { this.costoMantenimiento = costoMantenimiento; }
    public int getAnioInstalacion() { return anioInstalacion; }
    public void setAnioInstalacion(int anioInstalacion) { this.anioInstalacion = anioInstalacion; }
    public Fabricante getFabricante() { return fabricante; }
    public void setFabricante(Fabricante fabricante) { this.fabricante = fabricante; }

    public abstract String getTipo();
    public abstract String getDatoEspecifico();

    public static String dinero(double valor) { return String.format(Locale.forLanguageTag("es-AR"), "$ %,.2f", valor); }

    @Override public boolean equals(Object o) { return o instanceof Atraccion && ((Atraccion) o).idAtraccion == idAtraccion; }
    @Override public int hashCode() { return Integer.hashCode(idAtraccion); }
    @Override public String toString() {
        return "[" + idAtraccion + "] " + nombre + " | Capacidad: " + capacidadMaxima + " | Mant.: " + dinero(costoMantenimiento)
                + " | Año: " + anioInstalacion + " | Fab.: " + fabricante.getRazonSocial();
    }
}

