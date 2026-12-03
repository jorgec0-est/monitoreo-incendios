package cl.gestionemergencia;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.net.URL;

public class LoginDecorado {

    /** Formulario a la izquierda (40%) e imagen decorativa a la derecha (60%). */
    public static Parent decorar(Parent formulario) {
        StackPane panelLogin = new StackPane(formulario);
        panelLogin.setAlignment(Pos.CENTER);
        panelLogin.getStyleClass().add("panel-login");

        Region panelImagen = new Region();
        // Si existe foto.jpg se usa; si no, la ilustración fondo.png
        URL url = LoginDecorado.class.getResource("/recursos/foto.jpg");
        if (url == null) url = LoginDecorado.class.getResource("/recursos/fondo.png");
        if (url != null) {
            BackgroundSize cubrir = new BackgroundSize(
                    BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            panelImagen.setBackground(new Background(new BackgroundImage(
                    new Image(url.toExternalForm()),
                    BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER, cubrir)));
        } else {
            System.err.println("No se encontró la imagen en /recursos/");
        }

        GridPane raiz = new GridPane();
        ColumnConstraints izquierda = new ColumnConstraints();
        izquierda.setPercentWidth(40);
        ColumnConstraints derecha = new ColumnConstraints();
        derecha.setPercentWidth(60);
        raiz.getColumnConstraints().addAll(izquierda, derecha);
        RowConstraints fila = new RowConstraints();
        fila.setPercentHeight(100);
        raiz.getRowConstraints().add(fila);
        raiz.add(panelLogin, 0, 0);
        raiz.add(panelImagen, 1, 0);

        URL css = LoginDecorado.class.getResource("/recursos/login.css");
        if (css != null) raiz.getStylesheets().add(css.toExternalForm());
        return raiz;
    }

    /** Ícono de la ventana. */
    public static void ponerIcono(Stage stage) {
        for (int tam : new int[]{48, 128, 256, 512}) {
            URL url = LoginDecorado.class.getResource("/recursos/icono-" + tam + ".png");
            if (url != null) stage.getIcons().add(new Image(url.toExternalForm()));
        }
    }
}
