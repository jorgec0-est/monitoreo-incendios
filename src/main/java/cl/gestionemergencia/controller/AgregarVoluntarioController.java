package cl.gestionemergencia.controller;

import cl.gestionemergencia.model.Rol;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AgregarVoluntarioController {

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtNumero;

    @FXML
    private TextField txtRut;
    @FXML
    private ComboBox<Rol> cmbRol;

    @FXML
    private Label lblAdvertencia;
    @FXML
    public void initialize() {
        cmbRol.getItems().setAll(Rol.values());
    }

    @FXML
    public void guardarVoluntario(){
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String rut = txtRut.getText().trim();
        String numero = txtNumero.getText().trim();
        String email = txtEmail.getText().trim();

        lblAdvertencia.setText("");
        // En caso de mostrar un dato faltante, no se guarda
        if (nombre.isEmpty() || apellido.isEmpty() || rut.isEmpty() ||
                numero.isEmpty()|| email.isEmpty()){
            lblAdvertencia.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            lblAdvertencia.setText("Faltan datos faltantes");
            return;
        }
        /*
            Aquí se ingresa el constructor con los datos ingresados,
            pero igual se requiere un if para el enum
         */
        lblAdvertencia.setStyle("-fx-text-fill: #22C55E; -fx-font-weight: bold;");
        lblAdvertencia.setText("Bombero voluntario registrado");
    }
}