package cl.gestionemergencia;
import cl.gestionemergencia.util.Navegador;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.*;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/fxml/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Sistema Bomberos - Login");
        stage.setScene(scene);

        stage.setMaximized(true);

        stage.show();

        Navegador.inicializar(stage);
    }
}
