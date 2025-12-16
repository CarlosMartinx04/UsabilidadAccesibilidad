package org.example.usabilidadaccesibilidad;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloAñadirTarea implements Initializable {

    @FXML
    Text textTitulo, textPrioridad, textFechaLimite, textCompletada;

    @FXML
    Button btnGuardar, btnCancelar;

    @FXML
    ComboBox cbPrioridad;

    @FXML
    CheckBox cbCompletada;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        textTitulo.setText("Titulo");
        textPrioridad.setText("Prioridad");
        textFechaLimite.setText("Fecha limite");
        textCompletada.setText("Completada");

        btnGuardar.setText("Guardar");
        btnCancelar.setText("Cancelar");

    }
}
