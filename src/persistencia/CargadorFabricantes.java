package persistencia;
import entidades.Fabricante;
import java.io.*;
import java.util.*;

public class CargadorFabricantes {
    public static List<Fabricante> cargar() throws IOException{
        List<Fabricante> fabricantes = new ArrayList<>();
                try (BufferedReader br = new BufferedReader(new FileReader("fabricantes.csv"))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(",", -1);
                if (datos.length != 5) throw new IOException("Fila CSV incorrecta en fabricantes.csv");
                fabricantes.add(new Fabricante(Integer.parseInt(datos[0].trim()), datos[1].trim(), datos[2].trim(), Integer.parseInt(datos[3].trim()), datos[4].trim()));
            }
        }
        return fabricantes;
    }
}
