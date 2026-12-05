package cl.gestionemergencia.controller;
import cl.gestionemergencia.dao.*;
import cl.gestionemergencia.model.*;
import cl.gestionemergencia.util.Navegador;
import cl.gestionemergencia.util.ValidarRut;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.time.LocalDate;

// CLASE DE OPCION AGREGAR VOLUNTARIO
public class AgregarVoluntarioController {


    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnIncendios;
    @FXML
    private Button btnInicio;
    @FXML
    private Button btnVoluntarios;

    @FXML
    private ComboBox<Rol> cmbRol;
    @FXML
    private Label lblAdvertencia;

    @FXML
    private TextField txtApellido;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtNumero;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtUsuario;

    @FXML
    public void initialize() {
        // Para los roles
        cmbRol.getItems().setAll(Rol.values());
        cmbRol.setValue(Rol.VOLUNTARIO); //
    }

    @FXML
    public void guardarVoluntario(){
        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String numero = txtNumero.getText();
        String email = txtEmail.getText().trim();
        String username = txtUsuario.getText().trim();
        String password= txtPassword.getText().trim();

        Rol rolAsignado = cmbRol.getValue();

        lblAdvertencia.setText("");
        // Validamos que la contraseña tenga más de 8 caracteres
        if (password.length() <= 8) {
            // Mostramos el aviso en rojo
            lblAdvertencia.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            lblAdvertencia.setText("La contraseña debe tener más de 8 caracteres");
            return;
        }
        // En caso de mostrar un dato faltante, no se guarda
        if (nombre.isEmpty() || apellido.isEmpty() || rut.isEmpty() ||
                numero.isEmpty()|| email.isEmpty()||rolAsignado == null){
            lblAdvertencia.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            lblAdvertencia.setText("Faltan datos faltantes");
            return;
        }
        // Validamos que el RUT sea correcto usando la clase ValidarRut
        if (!ValidarRut.esValido(rut)) {
            lblAdvertencia.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            lblAdvertencia.setText("El RUT ingresado no es válido");
            return;
        }
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        try {
            if (rolAsignado == Rol.VOLUNTARIO) {
                // CREANDO USUARIO VOLUNTARIO
                LocalDate fecha = LocalDate.now();

                Voluntario voluntario = new Voluntario(0, rut, nombre, apellido, email, numero, Rol.VOLUNTARIO,
                        username, password, true, fecha, true, "Sin descripción");

                if (usuarioDAO.insertar(voluntario)) {
                    lblAdvertencia.setStyle("-fx-text-fill: #22C55E; -fx-font-weight: bold;");
                    lblAdvertencia.setText("Bombero voluntario registrado");
                }
            } else if (rolAsignado == Rol.ADMIN) {

                // CREANDO USUARIO ADMIN
                Admin administrador = new Admin(0, rut, nombre, apellido, email, numero, Rol.ADMIN,
                        username, password, true, "Administrador");

                if (usuarioDAO.insertar(administrador)) {
                    lblAdvertencia.setStyle("-fx-text-fill: #22C55E; -fx-font-weight: bold;");
                    lblAdvertencia.setText("Usuario administrador registrado");
                }
            }
        } catch (SQLException e) {
            lblAdvertencia.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            lblAdvertencia.setText("Error al registrar usuario");
            e.printStackTrace();
        }
    }
    @FXML
    public void mostrarInicio() {

    }

    @FXML
    public void mostrarIncendios() {

    }

    @FXML
    public void mostrarVoluntarios() {

    }

    @FXML
    public void cerrarSesion() {
        Navegador.cambiarVista("/fxml/login.fxml");
    }
}