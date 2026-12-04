package cl.gestionemergencia.controller;
import cl.gestionemergencia.util.Navegador;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
// DASHBOARD DE ADMIN
public class DashboarAdmindController {
    @FXML
    private Button btnIncendios;
    @FXML
    private Button btnInicio;
    @FXML
    private Button btnVoluntarios;

    @FXML
    private StackPane contenedorPrincipal;

    @FXML
    private Label lblTituloSeccion;
    @FXML
    private Label lblTotalActivas;
    @FXML
    private Label lblTotalMes;
    @FXML
    private Label lblUsuarioActivo;
    @FXML
    private Label lblVoluntariosDisp;

    @FXML
    private void cerrarSesion(ActionEvent event) {
        Navegador.salir();
    }

    @FXML
    private void mostrarIncendios(ActionEvent event) {

    }

    @FXML
    private void mostrarInicio(ActionEvent event) {

    }

    @FXML
    private void mostrarVoluntarios(ActionEvent event) {
        Navegador.cambiarVista("/fxml/voluntario.fxml");
        // Clase agregar voluntario
    }
}
