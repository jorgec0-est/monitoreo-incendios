package cl.gestionemergencia.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Navegador {

    private static Stage stage;
    public static void inicializar(Stage ventana) {
        stage = ventana;
    }

    public static void cambiarVista(String rutaFXML) {
        try {
            FXMLLoader loader = new FXMLLoader(Navegador.class.getResource(rutaFXML));
            Parent vista = loader.load();
            Scene scene = stage.getScene();

            if (scene == null) {
                stage.setScene(new Scene(vista));
            } else {
                scene.setRoot(vista);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void salir(){
        stage.close();
    }
}