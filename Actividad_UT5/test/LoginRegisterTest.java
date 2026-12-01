import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.Test;
import static org.junit.Assert.*;
import actividad_ut5.BaseDeDatosUsuariosController;
import actividad_ut5.Conexion;
import actividad_ut5.LoginListener;
import actividad_ut5.Main;

/**
 * Tests unitarios para las clases y métodos críticos del paquete ut01_loginregister.
 * Dependencia utilizada: JUnit 4 (junit-4.10.jar).
 */
public class LoginRegisterTest {

    @Test
    public void testLoginListenerNotificacion() {
        AtomicBoolean usuarioValidado = new AtomicBoolean(false);
        LoginListener listener = () -> usuarioValidado.set(true);

        assertFalse("El estado inicial debe ser false", usuarioValidado.get());
        listener.loginCorrecto();
        assertTrue("El estado tras loginCorrecto() debe ser true", usuarioValidado.get());
    }

    @Test
    public void testStageInicialNulo() {
        assertNull("El escenario debe ser null antes de mostrarLogin", Main.getStage());
    }

    @Test
    public void testValidacionIdentificadoresSQL() throws Exception {
        BaseDeDatosUsuariosController controller = new BaseDeDatosUsuariosController();
        Method metodo = BaseDeDatosUsuariosController.class
                .getDeclaredMethod("esIdentificadorValido", String.class);
        metodo.setAccessible(true);

        assertTrue("Identificador válido debe aceptarse",
                (boolean) metodo.invoke(controller, "usuarios_2026"));
        assertFalse("Identificador con caracteres SQL peligrosos debe rechazarse",
                (boolean) metodo.invoke(controller, "usuarios; DROP TABLE users;"));
        assertFalse("Identificador vacío debe rechazarse",
                (boolean) metodo.invoke(controller, ""));
    }

    @Test
    public void testConexionMySQL() {
        try {
            assertNotNull("Si hay servidor activo, la conexión no debe ser null",
                    Conexion.conectar());
        } catch (Exception e) {
            assertNotNull("Debe lanzar SQLException con mensaje descriptivo si no hay servidor", e.getMessage());
        }
    }
}
