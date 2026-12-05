import java.awt.Color;
import java.awt.Graphics;

/**
 * Jugador: el personaje que controla el usuario con los botones de flecha.
 * <p>
 * Se mueve a una velocidad fija y nunca puede salir de los límites de la
 * escena.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see BotonDireccion
 */
public class Jugador extends Entidad {

    /** Tamaño (ancho y alto) del jugador, en píxeles. */
    public static final int TAMANO = 34;

    /** Píxeles que avanza el jugador en cada movimiento. */
    private final int velocidad = 6;

    /**
     * Crea un jugador en la posición indicada.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Jugador(int x, int y) {
        super(x, y, TAMANO, TAMANO);
    }

    /**
     * Mueve al jugador un paso a la izquierda sin dejarle salir de la escena.
     */
    public void moverIzquierda() {
        x = Math.max(0, x - velocidad);
    }

    /**
     * Mueve al jugador un paso a la derecha sin dejarle salir de la escena.
     *
     * @param anchoEscena ancho total de la escena en píxeles
     */
    public void moverDerecha(int anchoEscena) {
        x = Math.min(anchoEscena - ancho, x + velocidad);
    }

    /**
     * Mueve al jugador un paso hacia arriba sin dejarle salir de la escena.
     */
    public void moverArriba() {
        y = Math.max(0, y - velocidad);
    }

    /**
     * Mueve al jugador un paso hacia abajo sin dejarle salir de la escena.
     *
     * @param altoEscena alto total de la escena en píxeles
     */
    public void moverAbajo(int altoEscena) {
        y = Math.min(altoEscena - alto, y + velocidad);
    }

    /**
     * Devuelve al jugador a una posición concreta (por ejemplo, la inicial
     * al reiniciar la partida).
     *
     * @param x nueva coordenada horizontal
     * @param y nueva coordenada vertical
     */
    public void recolocar(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Dibuja al jugador como un cuadrado azul de esquinas redondeadas con ojos.
     *
     * @param g contexto gráfico sobre el que se dibuja
     */
    @Override
    public void dibujar(Graphics g) {
        // Cuerpo
        g.setColor(new Color(35, 100, 200));
        g.fillRoundRect(x, y, ancho, alto, 10, 10);
        // Ojos
        g.setColor(Color.WHITE);
        g.fillOval(x + 7, y + 9, 8, 8);
        g.fillOval(x + 19, y + 9, 8, 8);
        g.setColor(Color.BLACK);
        g.fillOval(x + 10, y + 12, 3, 3);
        g.fillOval(x + 22, y + 12, 3, 3);
    }
}
