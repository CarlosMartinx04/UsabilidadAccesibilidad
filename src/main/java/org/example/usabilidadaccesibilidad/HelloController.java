package org.example.usabilidadaccesibilidad;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    Menu menuArchivo, menuEditar, menuAyuda;

    @FXML
    MenuItem itemNuevo, itemAbrir, itemGuardar, itemSalir, itemAñadirTarea, itemEditarTarea, itemGuardarTarea, itemAcercaDe;

    @FXML
    TableView tablaTareas;

    @FXML
    Button btnAñadir, btnEditar, btnEliminar, btnActualizar;

    @FXML
    Text text;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        menuArchivo.setText("Archivo");
        menuEditar.setText("Editar");
        menuAyuda.setText("Ayuda");

        itemNuevo.setText("Nuevo");
        itemAbrir.setText("Abrir");
        itemGuardar.setText("Guardar");
        itemSalir.setText("Salir");
        itemAñadirTarea.setText("Añadir Tarea");
        itemEditarTarea.setText("Editar Tarea");
        itemGuardarTarea.setText("Guardar Tarea");
        itemAcercaDe.setText("Acerca de");

        btnAñadir.setText("Añadir");
        btnEditar.setText("Editar");
        btnEliminar.setText("Elimminar");
        btnActualizar.setText("Actualizar");

        text.setText("Esperando accion");
    }


    public void onActionBtnAñadir(ActionEvent actionEvent) {

        try{
            FXMLLoader fxmlLoaderRegistrarse = new FXMLLoader(getClass().getResource("añadir_tarea.fxml"));
            Stage stageAñadirTarea = new Stage();
            stageAñadirTarea.setTitle("Añadir Tarea");
            stageAñadirTarea.setMinWidth(400);
            stageAñadirTarea.setMinHeight(300);
            Scene sceneAñadirTarea = new Scene(fxmlLoaderRegistrarse.load(), 200, 150);

            stageAñadirTarea.initModality(Modality.APPLICATION_MODAL);
            stageAñadirTarea.initStyle(StageStyle.UTILITY);
            stageAñadirTarea.setResizable(false);
            stageAñadirTarea.setScene(sceneAñadirTarea);
            stageAñadirTarea.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
