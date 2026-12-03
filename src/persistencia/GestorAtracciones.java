package persistencia;
import entidades.Atraccion;
import excepciones.AtraccionExistenteException;
import excepciones.AtraccionInvalidaException;
import java.io.*;
import java.util.*;

public class GestorAtracciones implements Crud<Atraccion> {
    private static final String ARCHIVO = "atracciones.bin";
    private static final String TXT = "alta_capacidad.txt";
    private List<Atraccion> atracciones = new ArrayList<>();

    @Override 
    public List<Atraccion> listar() { return new ArrayList<>(atracciones); }
    @Override 
    public void agregar(Atraccion a) throws AtraccionExistenteException, AtraccionInvalidaException, IOException {
        if (a == null) throw new AtraccionInvalidaException("Atracción inválida");
        for (Atraccion actual : atracciones) {
            if (actual.getIdAtraccion() == a.getIdAtraccion()) throw new AtraccionExistenteException("Ya existe una atracción con el ID " + a.getIdAtraccion());
        }
        List<Atraccion> copia = listar();
        copia.add(a);
        guardar(copia);
    }
    @Override 
    public void modificar(Atraccion anterior, Atraccion nueva) throws AtraccionInvalidaException, IOException {
        if (anterior.getIdAtraccion() != nueva.getIdAtraccion()) throw new AtraccionInvalidaException("No se puede modificar el ID de la atracción");
        List<Atraccion> copia = listar();
        copia.set(copia.indexOf(anterior), nueva);
        guardar(copia);
    }
    @Override 
    public void eliminar(Atraccion a) throws IOException {
        List<Atraccion> copia = listar();
        copia.remove(a);
        guardar(copia);
    }
    private void guardar(List<Atraccion> copia) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) { out.writeObject(copia); }
        atracciones = copia;
    }
    @SuppressWarnings("unchecked")
    public void cargar() throws IOException, ClassNotFoundException {
        if (!new File(ARCHIVO).exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARCHIVO))) { atracciones = (List<Atraccion>) in.readObject(); }
    }
    public double costoTotalMantenimiento() {
        double total = 0;
        for (Atraccion a : atracciones) total += a.getCostoMantenimiento();
        return total;
    }
    public int exportarAltaCapacidad() throws IOException {
        int cantidad = 0;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TXT))) {
            for (Atraccion a : atracciones) {
                if (a.getCapacidadMaxima() > 50) { bw.write(a.toString()); bw.newLine(); cantidad++; }
            }
        }
        return cantidad;
    }
    public String leerAltaCapacidad() throws IOException {
        if (!new File(TXT).exists()) throw new FileNotFoundException("Primero hay que exportar las atracciones de alta capacidad");
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(TXT))) {
            String linea;
            while ((linea = br.readLine()) != null) contenido.append(linea).append("\n");
        }
        return contenido.toString();
    }
}
