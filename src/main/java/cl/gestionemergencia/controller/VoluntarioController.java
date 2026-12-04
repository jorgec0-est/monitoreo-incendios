package cl.gestionemergencia.controller;
import cl.gestionemergencia.dao.VoluntarioDAO;
import cl.gestionemergencia.model.Voluntario;
import cl.gestionemergencia.util.Navegador;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class VoluntarioController {
    private final VoluntarioDAO voluntarioLista = new VoluntarioDAO();
    @FXML
    private TableColumn<Voluntario, String> colApellido;

    @FXML
    private TableColumn<Voluntario, Boolean> colEstado;

    @FXML
    private TableColumn<Voluntario, Integer> colId;

    @FXML
    private TableColumn<Voluntario, String> colNombre;

    @FXML
    private TableColumn<Voluntario,String> colRut;

    @FXML
    private TableView<Voluntario> tablaBomberos;

    @FXML
    public void initialize() throws SQLException {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cargarVoluntarios();
    }

    private void cargarVoluntarios() throws SQLException {
        tablaBomberos.setItems(
                FXCollections.observableArrayList(voluntarioLista.listar())
        );
    }

    @FXML
    private Button botonAgregar;
    @FXML
    private void agregarVoluntario(ActionEvent event) {
        Navegador.cambiarVista("/fxml/agregar_voluntario.fxml");
    }
}
