import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

/**
 * Clase base de todo lo que aparece en la escena del juego.
 * <p>
 * Cada entidad tiene una posición y un tamaño, sabe devolver su rectángulo
 * envolvente (para detectar colisiones) y sabe dibujarse a sí misma. No hereda
 * de ningún componente Swing: solo guarda datos.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see Jugador
 * @see Enemigo
 * @see Moneda
 */
public abstract class Entidad {

    /** Coordenada horizontal de la esquina superior izquierda, en píxeles. */
    protected int x;

    /** Coordenada vertical de la esquina superior izquierda, en píxeles. */
    protected int y;

    /** Ancho de la entidad, en píxeles. */
    protected int ancho;

    /** Alto de la entidad, en píxeles. */
    protected int alto;

    /**
     * Crea una entidad con la posición y el tamaño indicados.
     *
     * @param x     coordenada horizontal de la esquina superior izquierda
     * @param y     coordenada vertical de la esquina superior izquierda
     * @param ancho ancho de la entidad en píxeles
     * @param alto  alto de la entidad en píxeles
     */
    public Entidad(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    /**
     * Devuelve la coordenada horizontal de la entidad.
     *
     * @return posición X de la esquina superior izquierda
     */
    public int getX() {
        return x;
    }

    /**
     * Devuelve la coordenada vertical de la entidad.
     *
     * @return posición Y de la esquina superior izquierda
     */
    public int getY() {
        return y;
    }

    /**
     * Devuelve el ancho de la entidad.
     *
     * @return ancho en píxeles
     */
    public int getAncho() {
        return ancho;
    }

    /**
     * Devuelve el alto de la entidad.
     *
     * @return alto en píxeles
     */
    public int getAlto() {
        return alto;
    }

    /**
     * Devuelve el rectángulo envolvente de la entidad, que se usa para
     * detectar colisiones.
     *
     * @return un nuevo {@link Rectangle} con la posición y el tamaño actuales
     */
    public Rectangle getLimites() {
        return new Rectangle(x, y, ancho, alto);
    }

    /**
     * Comprueba si esta entidad se solapa con otra.
     *
     * @param otra entidad con la que se comprueba la colisión
     * @return {@code true} si los rectángulos envolventes se cortan;
     *         {@code false} en caso contrario
     */
    public boolean colisionaCon(Entidad otra) {
        return getLimites().intersects(otra.getLimites());
    }

    /**
     * Coloca la entidad en un punto aleatorio de la escena, de forma que
     * quede siempre completamente dentro de ella.
     *
     * @param anchoEscena ancho total de la escena en píxeles
     * @param altoEscena  alto total de la escena en píxeles
     * @param aleatorio   generador de números aleatorios a utilizar
     */
    public void colocarAleatoriamente(int anchoEscena, int altoEscena, Random aleatorio) {
        x = aleatorio.nextInt(Math.max(1, anchoEscena - ancho));
        y = aleatorio.nextInt(Math.max(1, altoEscena - alto));
    }

    /**
     * Dibuja la entidad. Cada subclase sabe cómo representarse; el panel
     * del juego solo se limita a llamar a este método.
     *
     * @param g contexto gráfico sobre el que se dibuja
     */
    public abstract void dibujar(Graphics g);
}
