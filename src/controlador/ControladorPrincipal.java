package controlador;
import entidades.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import persistencia.CargadorFabricantes;
import persistencia.GestorAtracciones;

public class ControladorPrincipal {
    @FXML private ListView<Atraccion> lista;
    private GestorAtracciones gestor = new GestorAtracciones();
    private List<Fabricante> fabricantes = new ArrayList<>();
    private boolean listo;

    @FXML private void initialize() {
        try {
            fabricantes = CargadorFabricantes.cargar();
            gestor.cargar();
            listo = true;
            actualizar();
        } catch (IOException | ClassNotFoundException | NumberFormatException e) { error("No se pudieron cargar los datos: " + e.getMessage()); }
    }
    private void actualizar() { lista.getItems().setAll(gestor.listar()); }
    private void error(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
    private Atraccion seleccionada() {
        Atraccion a = lista.getSelectionModel().getSelectedItem();
        if (a == null) error("Seleccioná una atracción de la lista");
        return a;
    }
    /** Abre una ventana aparte y espera a que se cierre. Devuelve su controlador. */
    private <T> T abrir(String fxml, String titulo, java.util.function.Consumer<T> preparar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/" + fxml));
            Parent root = loader.load();
            T controlador = loader.getController();
            preparar.accept(controlador);
            Stage ventana = new Stage();
            ventana.setTitle(titulo);
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(lista.getScene().getWindow());
            ventana.setScene(new Scene(root));
            ventana.showAndWait();
            return controlador;
        } catch (IOException e) { error("No se pudo abrir la ventana: " + e.getMessage()); return null; }
    }
    @FXML private void agregar() {
        if (!listo) return;
        abrir("vista_formulario.fxml", "Agregar atracción", (ControladorFormulario c) -> c.iniciar(gestor, fabricantes, null));
        actualizar();
    }
    @FXML private void modificar() {
        if (!listo) return;
        Atraccion a = seleccionada();
        if (a == null) return;
        abrir("vista_formulario.fxml", "Modificar atracción", (ControladorFormulario c) -> c.iniciar(gestor, fabricantes, a));
        actualizar();
    }
    @FXML private void eliminar() {
        if (!listo) return;
        Atraccion a = seleccionada();
        if (a == null) return;
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        Label contenido = new Label(a.toString());
        contenido.setWrapText(true);
        contenido.setPrefWidth(460);
        contenido.setMinHeight(javafx.scene.layout.Region.USE_PREF_SIZE);
        confirmacion.getDialogPane().setContent(contenido);
        confirmacion.setTitle("Eliminar atracción");
        confirmacion.setHeaderText("¿Eliminar esta atracción?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try { gestor.eliminar(a); actualizar(); }
            catch (IOException e) { error(e.getMessage()); }
        }
    }
    @FXML private void verDetalles() {
        Atraccion a = seleccionada();
        if (a == null) return;
        Fabricante f = a.getFabricante();
        Alert detalle = new Alert(Alert.AlertType.INFORMATION,
                "Tipo: " + a.getTipo() + "\nID: " + a.getIdAtraccion() + "\nNombre: " + a.getNombre()
                + "\nCapacidad máxima: " + a.getCapacidadMaxima() + " personas"
                + "\nMantenimiento mensual: " + Atraccion.dinero(a.getCostoMantenimiento())
                + "\nAño de instalación: " + a.getAnioInstalacion()
                + "\n" + a.getDatoEspecifico()
                + "\n\nFabricante: " + f.getRazonSocial() + "\nPaís: " + f.getPaisOrigen()
                + "\nFundado en: " + f.getAnioFundacion() + "\nEmail: " + f.getEmail());
        detalle.setTitle("Detalles");
        detalle.setHeaderText(a.getNombre());
        detalle.showAndWait();
    }
    @FXML private void exportar() {
        if (!listo) return;
        try {
            int n = gestor.exportarAltaCapacidad();
            Alert ok = new Alert(Alert.AlertType.INFORMATION, "Se exportaron " + n + " atracciones a alta_capacidad.txt");
            ok.setHeaderText(null);
            ok.showAndWait();
        } catch (IOException e) { error(e.getMessage()); }
    }
    @FXML private void verAltaCapacidad() {
        try {
            String texto = gestor.leerAltaCapacidad();
            abrir("vista_alta_capacidad.fxml", "Atracciones de alta capacidad", (ControladorAltaCapacidad c) -> c.mostrar(texto));
        } catch (IOException e) { error(e.getMessage()); }
    }
    @FXML private void verCosto() {
        abrir("vista_costo.fxml", "Costo total de mantenimiento", (ControladorCosto c) -> c.mostrar(gestor.costoTotalMantenimiento(), gestor.listar().size()));
    }
}
