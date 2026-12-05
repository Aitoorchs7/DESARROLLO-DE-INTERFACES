/**
 * Estados posibles de una partida.
 * <p>
 * {@link PanelJuego} guarda el estado actual y lo consulta para decidir qué
 * actualizar, qué dibujar y qué acciones de los botones tienen efecto.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 */
public enum Estado {
    /** Pantalla de bienvenida, a la espera de que se pulse "Jugar". */
    INICIO,
    /** La partida está en marcha: el temporizador actualiza el juego. */
    JUGANDO,
    /** La partida está detenida: el temporizador está parado. */
    PAUSA,
    /** Se han conseguido todos los puntos necesarios para ganar. */
    VICTORIA,
    /** Se han perdido todas las vidas. */
    DERROTA
}
