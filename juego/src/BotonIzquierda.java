/**
 * Flecha izquierda: botón que mueve al jugador a la izquierda mientras se mantiene
 * pulsado.
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see BotonDireccion
 */
public class BotonIzquierda extends BotonDireccion {

    /**
     * Crea el botón con el símbolo "←".
     *
     * @param escenario panel del juego sobre el que actúa el botón
     */
    public BotonIzquierda(PanelJuego escenario) {
        super("←", escenario);
    }

    /**
     * Avisa al escenario de que se ha pulsado o soltado la dirección izquierda.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    @Override
    protected void mover(boolean pulsado) {
        escenario.pulsarIzquierda(pulsado);
    }
}
