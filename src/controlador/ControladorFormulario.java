package controlador;
import entidades.*;
import excepciones.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.Year;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import persistencia.GestorAtracciones;

public class ControladorFormulario {
    @FXML private Label titulo, etiquetaDato;
    @FXML private TextField id, nombre, capacidad, costo, anio, dato;
    @FXML private ComboBox<Fabricante> fabricante;
    @FXML private RadioButton mecanica, acuatica;
    private GestorAtracciones gestor;
    private Atraccion original;

    /** Si recibe una atracción entra en modo modificar; si recibe null, en modo agregar. */
    public void iniciar(GestorAtracciones gestor, List<Fabricante> fabricantes, Atraccion a) {
        this.gestor = gestor;
        this.original = a;
        fabricante.getItems().setAll(fabricantes);
        if (a == null) { titulo.setText("Agregar Atracción"); return; }
        titulo.setText("Modificar Atracción");
        id.setText(String.valueOf(a.getIdAtraccion()));
        id.setDisable(true);
        nombre.setText(a.getNombre());
        capacidad.setText(String.valueOf(a.getCapacidadMaxima()));
        costo.setText(BigDecimal.valueOf(a.getCostoMantenimiento()).stripTrailingZeros().toPlainString());
        anio.setText(String.valueOf(a.getAnioInstalacion()));
        fabricante.setValue(a.getFabricante());
        mecanica.setDisable(true);
        acuatica.setDisable(true);
        if (a instanceof AtraccionMecanica) {
            dato.setText(BigDecimal.valueOf(((AtraccionMecanica) a).getVelocidadMaxima()).stripTrailingZeros().toPlainString());
        } else {
            acuatica.setSelected(true);
            dato.setText(BigDecimal.valueOf(((AtraccionAcuatica) a).getProfundidadMaxima()).stripTrailingZeros().toPlainString());
        }
        cambiarTipo();
    }
    @FXML private void cambiarTipo() {
        etiquetaDato.setText(mecanica.isSelected() ? "Velocidad máxima (km/h):" : "Profundidad máxima (m):");
    }
    private Atraccion leer() throws AtraccionInvalidaException {
        int codigo, cap, anioInst;
        double c, d;
        try {
            codigo = Integer.parseInt(id.getText().trim());
            cap = Integer.parseInt(capacidad.getText().trim());
            anioInst = Integer.parseInt(anio.getText().trim());
            c = Double.parseDouble(costo.getText().trim().replace(',', '.'));
            d = Double.parseDouble(dato.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) { throw new AtraccionInvalidaException("Los campos numéricos deben contener números válidos"); }
        if (codigo <= 0) throw new AtraccionInvalidaException("El ID debe ser mayor a 0");
        if (nombre.getText().trim().isEmpty()) throw new AtraccionInvalidaException("El nombre no puede estar vacío");
        if (cap <= 0) throw new AtraccionInvalidaException("La capacidad máxima debe ser mayor a 0");
        if (!Double.isFinite(c) || c < 0) throw new AtraccionInvalidaException("El costo de mantenimiento no puede ser negativo");
        if (anioInst < 1800 || anioInst > Year.now().getValue()) throw new AtraccionInvalidaException("El año de instalación debe estar entre 1800 y " + Year.now().getValue());
        if (fabricante.getValue() == null) throw new AtraccionInvalidaException("Seleccioná un fabricante");
        if (!Double.isFinite(d) || d <= 0) throw new AtraccionInvalidaException(mecanica.isSelected() ? "La velocidad máxima debe ser mayor a 0" : "La profundidad máxima debe ser mayor a 0");
        if (mecanica.isSelected()) return new AtraccionMecanica(codigo, nombre.getText().trim(), cap, c, anioInst, fabricante.getValue(), d);
        return new AtraccionAcuatica(codigo, nombre.getText().trim(), cap, c, anioInst, fabricante.getValue(), d);
    }
    @FXML private void guardar() {
        try {
            Atraccion nueva = leer();
            if (original == null) gestor.agregar(nueva); else gestor.modificar(original, nueva);
            cancelar();
        } catch (AtraccionExistenteException | AtraccionInvalidaException | IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, e.getMessage());
            alerta.setHeaderText(null);
            alerta.showAndWait();
        }
    }
    @FXML private void cancelar() { id.getScene().getWindow().hide(); }
}
