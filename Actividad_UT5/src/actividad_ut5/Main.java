package actividad_ut5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal del componente visual JavaFX de login de usuarios.
 * Gestiona la carga de las vistas FXML de acceso y configuración de base de datos,
 * exponiendo métodos públicos para su integración en aplicaciones externas.
 *
 * @author Tomás
 * @see LoginListener
 * @see LoginController
 * @see BaseDeDatosUsuariosController
 */
public class Main extends Application {

    /** Escenario principal sobre el que se renderizan las vistas del componente. */
    private static Stage escenarioPrincipal;

    /** Listener que notifica a la clase externa cuando el usuario resulta validado. */
    private static LoginListener loginListener;

    /**
     * Devuelve el escenario principal gestionado actualmente por el componente.
     *
     * @return Instancia activa de {@link Stage}, o {@code null} si aún no se ha iniciado.
     */
    public static Stage getStage() {
        return escenarioPrincipal;
    }

    /**
     * Inicia el componente de login en el escenario indicado y registra el listener
     * público que permite comprobar si el usuario resulta validado.
     *
     * @param stage    Escenario {@link Stage} de la aplicación anfitriona.
     * @param listener Implementación de {@link LoginListener} invocada tras validar al usuario.
     */
    public static void mostrarLogin(Stage stage, LoginListener listener) {
        escenarioPrincipal = stage;
        loginListener = listener;
        mostrarLogin();
    }

    @Override
    public void start(Stage stage) {
        escenarioPrincipal = stage;
        mostrarLogin();
    }

    /**
     * Carga y muestra la vista de inicio de sesión ({@code Login.fxml}) en el escenario principal.
     */
    public static void mostrarLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("Login.fxml"));
            Parent root = loader.load();
            LoginController controller = loader.getController();
            controller.setLoginListener(loginListener);

            Scene scene = new Scene(root, 520.0, 420.0);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());

            escenarioPrincipal.setTitle("UT01 - Acceso de usuarios");
            escenarioPrincipal.setScene(scene);
            escenarioPrincipal.setResizable(false);
            escenarioPrincipal.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Cambia la escena actual a la vista de configuración de base de datos MySQL
     * ({@code BaseDeDatosUsuarios.fxml}).
     */
    public static void mostrarConfiguracionBD() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("BaseDeDatosUsuarios.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 520.0, 520.0);
            scene.getStylesheets().add(Main.class.getResource("style.css").toExternalForm());

            escenarioPrincipal.setTitle("Configuración de base de datos");
            escenarioPrincipal.setScene(scene);
            escenarioPrincipal.setResizable(false);
            escenarioPrincipal.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método de entrada cuando el componente se ejecuta de forma autónoma.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
