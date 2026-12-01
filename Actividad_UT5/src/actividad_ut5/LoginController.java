package actividad_ut5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;

/**
 * Controlador de la vista {@code Login.fxml}. Gestiona la validación de credenciales
 * contra la base de datos MySQL y notifica el resultado al {@link LoginListener}.
 *
 * @author Tomás
 */
public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    /** Listener externo al que se notifica la validación exitosa. */
    private LoginListener listener;

    /**
     * Asigna el listener externo que recibirá la notificación de acceso válido.
     *
     * @param listener Instancia de {@link LoginListener}.
     */
    public void setLoginListener(LoginListener listener) {
        this.listener = listener;
    }

    @FXML
    private void abrirConfiguracionBD() {
        Main.mostrarConfiguracionBD();
    }

    @FXML
    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos vacíos", "Introduce el usuario y la contraseña.");
            return;
        }

        String sql = "SELECT first_name FROM employees.employees WHERE first_name = ? AND last_name = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Acceso correcto", "Bienvenido, " + usuario);
                    if (listener != null) {
                        listener.loginCorrecto();
                    }
                } else {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error de acceso", "El usuario o la contraseña son incorrectos.");
                }
            }
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión", "No se pudo acceder a MySQL.\n" + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        if (txtUsuario.getScene() != null) {
            alerta.initOwner(txtUsuario.getScene().getWindow());
        }
        alerta.initModality(Modality.WINDOW_MODAL);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
