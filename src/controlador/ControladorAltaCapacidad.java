
package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class ControladorAltaCapacidad {
    @FXML 
    private TextArea contenido;
    public void mostrar(String texto){
        contenido.setText(texto.isEmpty()? "No hay atracciones de alta capacidad.": texto);
    }
    @FXML
    private void cerrar(){
        contenido.getScene().getWindow().hide();
    }
}
