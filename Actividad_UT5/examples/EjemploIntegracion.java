package ejemplo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import ut01_loginregister.LoginListener;
import ut01_loginregister.Main;

/**
 * Ejemplo de integración del componente ut01_loginregister en una aplicación JavaFX externa.
 */
public class EjemploIntegracion extends Application {

    private Stage stagePrincipal;

    @Override
    public void start(Stage stage) {
        this.stagePrincipal = stage;

        // Muestra el componente de login y define la acción cuando el usuario resulta validado
        Main.mostrarLogin(stagePrincipal, new LoginListener() {
            @Override
            public void loginCorrecto() {
                abrirAplicacionPrincipal();
            }
        });
    }

    private void abrirAplicacionPrincipal() {
        StackPane root = new StackPane(new Label("Usuario validado correctamente. Acceso concedido."));
        stagePrincipal.setTitle("Aplicación Principal - Actividad_UT5");
        stagePrincipal.setScene(new Scene(root, 600, 400));
        stagePrincipal.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
