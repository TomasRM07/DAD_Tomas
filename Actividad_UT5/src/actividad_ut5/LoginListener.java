package actividad_ut5;

/**
 * Interfaz de notificación que permite a clases externas comprobar y reaccionar
 * cuando el usuario ha sido validado correctamente.
 *
 * @author Tomás
 */
public interface LoginListener {

    /**
     * Método invocado automáticamente cuando la autenticación resulta exitosa.
     */
    void loginCorrecto();
}
