import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

/**
 * Moneda: objeto recogible que da un punto al jugador. Al recogerla, cambia
 * de sitio.
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see Jugador
 */
public class Moneda extends Entidad {

    /** Tamaño (ancho y alto) de la moneda, en píxeles. */
    public static final int TAMANO = 22;

    /**
     * Crea una moneda en la posición indicada.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Moneda(int x, int y) {
        super(x, y, TAMANO, TAMANO);
    }

    /**
     * Hace reaparecer la moneda en otro punto aleatorio, sin que quede justo
     * encima del jugador.
     *
     * @param jugador     entidad con la que no debe solaparse
     * @param anchoEscena ancho total de la escena en píxeles
     * @param altoEscena  alto total de la escena en píxeles
     * @param aleatorio   generador de números aleatorios a utilizar
     */
    public void reaparecerLejosDe(Entidad jugador, int anchoEscena, int altoEscena, Random aleatorio) {
        do {
            colocarAleatoriamente(anchoEscena, altoEscena, aleatorio);
        } while (colisionaCon(jugador));
    }

    /**
     * Dibuja la moneda como un círculo dorado con dos aros marrones.
     *
     * @param g contexto gráfico sobre el que se dibuja
     */
    @Override
    public void dibujar(Graphics g) {
        g.setColor(new Color(240, 170, 20));
        g.fillOval(x, y, ancho, alto);
        g.setColor(new Color(160, 100, 0));
        g.drawOval(x, y, ancho, alto);
        g.drawOval(x + 5, y + 5, ancho - 10, alto - 10);
    }
}
