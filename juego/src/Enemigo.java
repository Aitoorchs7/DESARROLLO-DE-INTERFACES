import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

/**
 * Enemigo: un objeto que se mueve solo por la escena y rebota en los bordes.
 * Si toca al jugador, este pierde una vida.
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see Jugador
 */
public class Enemigo extends Entidad {

    /** Tamaño (ancho y alto) del enemigo, en píxeles. */
    public static final int TAMANO = 32;

    /** Desplazamiento horizontal por actualización (su signo indica la dirección). */
    private int dx;

    /** Desplazamiento vertical por actualización (su signo indica la dirección). */
    private int dy;

    /**
     * Crea un enemigo con una velocidad y una dirección aleatorias.
     * <p>
     * La velocidad en cada eje está entre 2 y 4 píxeles, y el sentido
     * (positivo o negativo) se elige al azar.
     * </p>
     *
     * @param x         coordenada horizontal inicial
     * @param y         coordenada vertical inicial
     * @param aleatorio generador de números aleatorios para la velocidad y la dirección
     */
    public Enemigo(int x, int y, Random aleatorio) {
        super(x, y, TAMANO, TAMANO);
        // Velocidad entre 2 y 4 en cada eje, con direccion aleatoria
        dx = (2 + aleatorio.nextInt(3)) * (aleatorio.nextBoolean() ? 1 : -1);
        dy = (2 + aleatorio.nextInt(3)) * (aleatorio.nextBoolean() ? 1 : -1);
    }

    /**
     * Avanza un paso según su velocidad y, si llega a un borde de la escena,
     * invierte la dirección en ese eje (rebote).
     *
     * @param anchoEscena ancho total de la escena en píxeles
     * @param altoEscena  alto total de la escena en píxeles
     */
    public void moverAutomaticamente(int anchoEscena, int altoEscena) {
        x += dx;
        y += dy;

        // Rebote horizontal
        if (x <= 0) {
            x = 0;
            dx = Math.abs(dx);
        } else if (x + ancho >= anchoEscena) {
            x = anchoEscena - ancho;
            dx = -Math.abs(dx);
        }

        // Rebote vertical
        if (y <= 0) {
            y = 0;
            dy = Math.abs(dy);
        } else if (y + alto >= altoEscena) {
            y = altoEscena - alto;
            dy = -Math.abs(dy);
        }
    }

    /**
     * Hace reaparecer al enemigo en un punto aleatorio a más de 150 píxeles
     * del jugador. Se usa tras un choque para que no le quite vidas seguidas.
     *
     * @param jugador     entidad de la que debe alejarse
     * @param anchoEscena ancho total de la escena en píxeles
     * @param altoEscena  alto total de la escena en píxeles
     * @param aleatorio   generador de números aleatorios a utilizar
     */
    public void reaparecerLejosDe(Entidad jugador, int anchoEscena, int altoEscena, Random aleatorio) {
        do {
            colocarAleatoriamente(anchoEscena, altoEscena, aleatorio);
        } while (distanciaA(jugador) < 150);
    }

    /**
     * Calcula la distancia en línea recta entre la esquina superior izquierda
     * de este enemigo y la de otra entidad.
     *
     * @param otra entidad a la que se mide la distancia
     * @return distancia en píxeles
     */
    private double distanciaA(Entidad otra) {
        return Math.hypot(x - otra.getX(), y - otra.getY());
    }

    /**
     * Dibuja al enemigo como un círculo rojo con ojos enfadados.
     *
     * @param g contexto gráfico sobre el que se dibuja
     */
    @Override
    public void dibujar(Graphics g) {
        // Cuerpo
        g.setColor(new Color(200, 40, 50));
        g.fillOval(x, y, ancho, alto);
        // Ojos enfadados
        g.setColor(Color.WHITE);
        g.fillOval(x + 7, y + 9, 7, 7);
        g.fillOval(x + 18, y + 9, 7, 7);
        g.setColor(Color.BLACK);
        g.fillOval(x + 9, y + 11, 3, 3);
        g.fillOval(x + 20, y + 11, 3, 3);
        g.drawLine(x + 6, y + 6, x + 14, y + 9);
        g.drawLine(x + 26, y + 6, x + 18, y + 9);
    }
}
