
package controlador;

import entidades.Atraccion;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControladorCosto {
    @FXML 
    private Label total, cantidad;
    public void mostrar(double costo, int atracciones){
        total.setText(Atraccion.dinero(costo));
        cantidad.setText("Atracciones registradas: " + atracciones);
    }
    @FXML private void cerrar() {
        total.getScene().getWindow().hide();
    }
}
