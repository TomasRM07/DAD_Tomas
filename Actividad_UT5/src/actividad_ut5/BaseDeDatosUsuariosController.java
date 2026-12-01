package actividad_ut5;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;

/**
 * Controlador de la vista {@code BaseDeDatosUsuarios.fxml}. Permite configurar,
 * validar y probar la conexión hacia el servidor MySQL externo sin necesidad de
 * editar el código fuente del componente distribuido.
 *
 * @author Tomás
 */
public class BaseDeDatosUsuariosController implements Initializable {

    @FXML
    private TextField txtUsuarioBD;

    @FXML
    private PasswordField txtPasswordBD;

    @FXML
    private TextField txtNombreBD;

    @FXML
    private TextField txtTabla;

    @FXML
    private TextField txtCampoUsuario;

    @FXML
    private TextField txtCampoPassword;

    /** Almacenamiento persistente de las preferencias de conexión MySQL. */
    private final Preferences preferencias =
            Preferences.userNodeForPackage(BaseDeDatosUsuariosController.class);

    @FXML
    private void mostrarLogin() {
        Main.mostrarLogin();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarConfiguracion();
    }

    private void cargarConfiguracion() {
        txtUsuarioBD.setText(preferencias.get("usuarioBD", "root"));
        txtPasswordBD.setText(preferencias.get("passwordBD", ""));
        txtNombreBD.setText(preferencias.get("nombreBD", "logins"));
        txtTabla.setText(preferencias.get("tabla", "users"));
        txtCampoUsuario.setText(preferencias.get("campoUsuario", "usuario"));
        txtCampoPassword.setText(preferencias.get("campoPassword", "password"));
    }

    @FXML
    private void guardarConfiguracion() {
        String usuarioBD = txtUsuarioBD.getText().trim();
        String passwordBD = txtPasswordBD.getText();
        String nombreBD = txtNombreBD.getText().trim();
        String tabla = txtTabla.getText().trim();
        String campoUsuario = txtCampoUsuario.getText().trim();
        String campoPassword = txtCampoPassword.getText().trim();

        if (usuarioBD.isEmpty() || nombreBD.isEmpty() || tabla.isEmpty()
                || campoUsuario.isEmpty() || campoPassword.isEmpty()) {
            mostrarMensaje(Alert.AlertType.WARNING, "Datos incompletos",
                    "Completa todos los campos obligatorios.");
            return;
        }

        if (!esIdentificadorValido(nombreBD) || !esIdentificadorValido(tabla)
                || !esIdentificadorValido(campoUsuario) || !esIdentificadorValido(campoPassword)) {
            mostrarMensaje(Alert.AlertType.WARNING, "Nombre no válido",
                    "Los nombres de la base de datos, tabla y campos solo pueden contener letras, números y guion bajo, y no pueden empezar por un número.");
            return;
        }

        try {
            preferencias.put("usuarioBD", usuarioBD);
            preferencias.put("passwordBD", passwordBD);
            preferencias.put("nombreBD", nombreBD);
            preferencias.put("tabla", tabla);
            preferencias.put("campoUsuario", campoUsuario);
            preferencias.put("campoPassword", campoPassword);
            preferencias.flush();
            mostrarMensaje(Alert.AlertType.INFORMATION, "Configuración guardada",
                    "La configuración se ha guardado correctamente.");
        } catch (BackingStoreException e) {
            mostrarMensaje(Alert.AlertType.ERROR, "Error al guardar",
                    "No se pudo guardar la configuración.");
        }
    }

    @FXML
    private void probarConexion() {
        String usuarioBD = txtUsuarioBD.getText().trim();
        String passwordBD = txtPasswordBD.getText();
        String nombreBD = txtNombreBD.getText().trim();

        if (usuarioBD.isEmpty() || nombreBD.isEmpty()) {
            mostrarMensaje(Alert.AlertType.WARNING, "Datos incompletos",
                    "Introduce el usuario y el nombre de la base de datos.");
            return;
        }

        if (!esIdentificadorValido(nombreBD)) {
            mostrarMensaje(Alert.AlertType.WARNING, "Nombre no válido",
                    "El nombre de la base de datos no es válido.");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/" + nombreBD + "?serverTimezone=UTC";
        try (Connection conexion = DriverManager.getConnection(url, usuarioBD, passwordBD)) {
            mostrarMensaje(Alert.AlertType.INFORMATION, "Conexión correcta",
                    "Se ha conectado correctamente a MySQL.");
        } catch (SQLException e) {
            mostrarMensaje(Alert.AlertType.ERROR, "Error de conexión",
                    "No se pudo conectar a MySQL.\n" + e.getMessage());
        }
    }

    private boolean esIdentificadorValido(String valor) {
        return valor != null && valor.matches("[a-zA-Z_][a-zA-Z0-9_]*");
    }

    private void mostrarMensaje(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.initModality(Modality.APPLICATION_MODAL);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
