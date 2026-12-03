package cl.gestionemergencia.controller;

import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.stage.Stage;
import java.io.IOException;


public class LoginController {
    @FXML
    private Button btotnIngresar;

    @FXML
    private PasswordField campoPassword;

    @FXML
    private TextField campoUsuario;
    @FXML
    private Label ingresoError;
    @FXML
    private void ingresar() {
        // ----------- CÓDIGO DE USUARIO --------------------
        String user1 = "root";
        String password1 = "12345678";
        // --------------------------------------------------
        String user = campoUsuario.getText().trim();
        String password = campoPassword.getText().trim();

        /*
            Mensaje de error color rojo cuando se ingresa contraseña incorrecta,
            cuando se ingresa correcta se vuelve verde
         */
        ingresoError.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
        ingresoError.setText("");
        // Validar
        if (user.isEmpty()) {
            System.out.println("1");
            ingresoError.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            ingresoError.setText("Ingrese el usuario");
        } else if (password.isEmpty()) {
            System.out.println("2");
            ingresoError.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
            ingresoError.setText("Contraseña vacía");
        } else if (password.length() < 8){
            System.out.println("3");

            ingresoError.setText("Mínimo 8 carácteres en la contraseña");
        } else {
            if (user.equals(user1) && password.equals(password1)){
                System.out.println("4");

                ingresoError.setStyle("-fx-text-fill: #22C55E; -fx-font-weight: bold;");
                ingresoError.setText("Credenciales correctos");

                // Crear un cambio de ruta
            } else {
                System.out.println("5");

                ingresoError.setStyle("-fx-text-fill: #EF4444; -fx-font-weight: bold;");
                ingresoError.setText("Contraseña incorrecta");
            }
        }

    }

    // Cambia de interfaz
}
