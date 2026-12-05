/**
 * Flecha derecha: botón que mueve al jugador a la derecha mientras se mantiene
 * pulsado.
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see BotonDireccion
 */
public class BotonDerecha extends BotonDireccion {

    /**
     * Crea el botón con el símbolo "→".
     *
     * @param escenario panel del juego sobre el que actúa el botón
     */
    public BotonDerecha(PanelJuego escenario) {
        super("→", escenario);
    }

    /**
     * Avisa al escenario de que se ha pulsado o soltado la dirección derecha.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    @Override
    protected void mover(boolean pulsado) {
        escenario.pulsarDerecha(pulsado);
    }
}
