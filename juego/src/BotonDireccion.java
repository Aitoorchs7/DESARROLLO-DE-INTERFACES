import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Botón de dirección: clase base de las flechas de movimiento.
 * <p>
 * Avisa al escenario al pulsarlo ({@code true}) y al soltarlo ({@code false}),
 * de modo que el jugador siga moviéndose mientras el botón se mantiene
 * apretado. Cada subclase decide hacia dónde se mueve el jugador.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see BotonArriba
 * @see BotonAbajo
 * @see BotonIzquierda
 * @see BotonDerecha
 */
public abstract class BotonDireccion extends JButton {

    /** Escenario al que este botón comunica si está pulsado o no. */
    protected final PanelJuego escenario;

    /**
     * Crea un botón de dirección con el texto indicado y registra los eventos
     * de ratón para detectar cuándo se pulsa y cuándo se suelta.
     *
     * @param texto     texto (símbolo) que muestra el botón, por ejemplo una flecha
     * @param escenario panel del juego sobre el que actúa el botón
     */
    public BotonDireccion(String texto, PanelJuego escenario) {
        super(texto);
        this.escenario = escenario;

        setFont(new Font("Arial", Font.BOLD, 18));
        setPreferredSize(new Dimension(60, 35));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mover(true);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                mover(false);
            }
        });
    }

    /**
     * Indica al escenario si la dirección de este botón está activa. Cada
     * flecha lo implementa llamando al método correspondiente del escenario.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    protected abstract void mover(boolean pulsado);
}
