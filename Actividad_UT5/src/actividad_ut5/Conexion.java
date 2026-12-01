package actividad_ut5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.prefs.Preferences;

/**
 * Gestiona la conexión JDBC hacia un servidor MySQL local o remoto utilizando
 * los parámetros almacenados externamente mediante {@link Preferences}, sin
 * necesidad de modificar el código fuente del componente.
 *
 * @author Tomás
 * @see BaseDeDatosUsuariosController
 */
public class Conexion {

    /** Nodo de preferencias del usuario donde se persisten los datos de conexión. */
    private static final Preferences preferencias =
            Preferences.userNodeForPackage(BaseDeDatosUsuariosController.class);

    /**
     * Establece y devuelve una conexión activa con la base de datos MySQL configurada.
     *
     * @return Objeto {@link Connection} conectado al servidor MySQL.
     * @throws SQLException Si ocurre un error de red o autenticación con la base de datos.
     */
    public static Connection conectar() throws SQLException {
        String usuarioBD = preferencias.get("usuarioBD", "root");
        String passwordBD = preferencias.get("passwordBD", "");
        String nombreBD = preferencias.get("nombreBD", "logins");
        String url = "jdbc:mysql://localhost:3306/" + nombreBD + "?serverTimezone=UTC";
        return DriverManager.getConnection(url, usuarioBD, passwordBD);
    }
}
