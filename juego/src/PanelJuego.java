import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Escenario del juego: hereda de {@link JPanel} y dibuja todo en
 * {@link #paintComponent(Graphics)}.
 * <p>
 * Sigue este patrón: los botones modifican el estado, un {@link Timer}
 * actualiza el juego, se comprueban las colisiones y las reglas, se pide
 * repintar y se dibuja.
 * </p>
 * <p>
 * Reglas: el jugador debe recoger {@value #PUNTOS_PARA_GANAR} monedas
 * esquivando a los enemigos. Empieza con {@value #VIDAS_INICIALES} vidas y
 * pierde una cada vez que toca a un enemigo. Cada
 * {@value #PUNTOS_POR_ENEMIGO_NUEVO} puntos aparece un enemigo más, hasta un
 * máximo de {@value #MAX_ENEMIGOS}.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see Estado
 * @see Jugador
 * @see Enemigo
 * @see Moneda
 */
public class PanelJuego extends JPanel {

    /** Ancho del escenario, en píxeles. */
    public static final int ANCHO = 640;

    /** Alto del escenario, en píxeles. */
    public static final int ALTO = 420;

    /** Vidas con las que empieza cada partida. */
    private static final int VIDAS_INICIALES = 3;

    /** Puntos que hay que conseguir para ganar la partida. */
    private static final int PUNTOS_PARA_GANAR = 10;

    /** Cada cuántos puntos aparece un enemigo nuevo. */
    private static final int PUNTOS_POR_ENEMIGO_NUEVO = 3;

    /** Número máximo de enemigos simultáneos en la escena. */
    private static final int MAX_ENEMIGOS = 5;

    // Modelo

    /** Personaje controlado por el usuario. */
    private Jugador jugador;

    /** Moneda que hay que recoger para sumar puntos. */
    private Moneda moneda;

    /** Enemigos que hay actualmente en la escena. */
    private final List<Enemigo> enemigos = new ArrayList<>();

    /** Puntos conseguidos en la partida actual. */
    private int puntos;

    /** Vidas que le quedan al jugador. */
    private int vidas;

    /** Estado actual de la partida. */
    private Estado estado = Estado.INICIO;

    // Direcciones que estan pulsadas ahora mismo (las cambian los botones)

    /** {@code true} mientras el botón de izquierda está pulsado. */
    private boolean izquierda;

    /** {@code true} mientras el botón de derecha está pulsado. */
    private boolean derecha;

    /** {@code true} mientras el botón de arriba está pulsado. */
    private boolean arriba;

    /** {@code true} mientras el botón de abajo está pulsado. */
    private boolean abajo;

    /** Generador de números aleatorios para colocar monedas y enemigos. */
    private final Random aleatorio = new Random();

    /** Temporizador que actualiza el juego unos 60 veces por segundo. */
    private final Timer temporizador;

    /**
     * Crea el escenario: fija su tamaño y color de fondo, deja preparada una
     * partida nueva y crea el temporizador (que se reutiliza durante toda la
     * ejecución, pero aún no está arrancado).
     */
    public PanelJuego() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(new Color(245, 248, 240));

        prepararPartida();

        // Un unico Timer que se reutiliza durante toda la ejecucion
        temporizador = new Timer(16, e -> actualizarJuego());
    }

    // ---------------------------------------------------------------
    // CONTROL DE LA PARTIDA (los llaman los botones de la ventana)
    // ---------------------------------------------------------------

    /**
     * Empieza la partida. Solo tiene efecto si el juego está en la pantalla
     * de bienvenida ({@link Estado#INICIO}).
     */
    public void iniciar() {
        if (estado == Estado.INICIO) {
            estado = Estado.JUGANDO;
            temporizador.start();
            repaint();
        }
    }

    /**
     * Pausa la partida si está en marcha, o la reanuda si estaba en pausa.
     * En cualquier otro estado no hace nada, salvo repintar.
     */
    public void alternarPausa() {
        if (estado == Estado.JUGANDO) {
            estado = Estado.PAUSA;
            temporizador.stop();
        } else if (estado == Estado.PAUSA) {
            estado = Estado.JUGANDO;
            temporizador.start();
        }
        repaint();
    }

    /**
     * Reinicia la partida desde cero y la pone en marcha, sea cual sea el
     * estado en el que estuviera.
     */
    public void reiniciar() {
        prepararPartida();
        estado = Estado.JUGANDO;
        if (!temporizador.isRunning()) {
            temporizador.start();
        }
        repaint();
    }

    /**
     * Deja todo como al principio de una partida nueva: puntos y vidas
     * iniciales, jugador abajo y centrado, una moneda y dos enemigos.
     */
    private void prepararPartida() {
        puntos = 0;
        vidas = VIDAS_INICIALES;
        izquierda = derecha = arriba = abajo = false;

        jugador = new Jugador((ANCHO - Jugador.TAMANO) / 2, ALTO - Jugador.TAMANO - 20);

        moneda = new Moneda(0, 0);
        moneda.reaparecerLejosDe(jugador, ANCHO, ALTO, aleatorio);

        enemigos.clear();
        anadirEnemigo();
        anadirEnemigo();
    }

    /**
     * Añade un enemigo nuevo a la escena, colocado lejos del jugador.
     */
    private void anadirEnemigo() {
        Enemigo nuevo = new Enemigo(0, 0, aleatorio);
        nuevo.reaparecerLejosDe(jugador, ANCHO, ALTO, aleatorio);
        enemigos.add(nuevo);
    }

    // ---------------------------------------------------------------
    // MOVIMIENTO DEL JUGADOR (lo llaman los botones de flecha)
    // pulsado = true al apretar el boton, false al soltarlo.
    // Al apretar se mueve ya un paso, y mientras se mantiene
    // pulsado el Timer sigue moviendo al jugador.
    // ---------------------------------------------------------------

    /**
     * Registra si el botón de izquierda está pulsado. Al pulsarlo, y si la
     * partida está en marcha, el jugador da ya un paso; mientras se mantenga
     * apretado, el temporizador seguirá moviéndolo.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    public void pulsarIzquierda(boolean pulsado) {
        izquierda = pulsado;
        if (pulsado && estado == Estado.JUGANDO) {
            jugador.moverIzquierda();
            repaint();
        }
    }

    /**
     * Registra si el botón de derecha está pulsado. Al pulsarlo, y si la
     * partida está en marcha, el jugador da ya un paso; mientras se mantenga
     * apretado, el temporizador seguirá moviéndolo.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    public void pulsarDerecha(boolean pulsado) {
        derecha = pulsado;
        if (pulsado && estado == Estado.JUGANDO) {
            jugador.moverDerecha(ANCHO);
            repaint();
        }
    }

    /**
     * Registra si el botón de arriba está pulsado. Al pulsarlo, y si la
     * partida está en marcha, el jugador da ya un paso; mientras se mantenga
     * apretado, el temporizador seguirá moviéndolo.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    public void pulsarArriba(boolean pulsado) {
        arriba = pulsado;
        if (pulsado && estado == Estado.JUGANDO) {
            jugador.moverArriba();
            repaint();
        }
    }

    /**
     * Registra si el botón de abajo está pulsado. Al pulsarlo, y si la
     * partida está en marcha, el jugador da ya un paso; mientras se mantenga
     * apretado, el temporizador seguirá moviéndolo.
     *
     * @param pulsado {@code true} al apretar el botón; {@code false} al soltarlo
     */
    public void pulsarAbajo(boolean pulsado) {
        abajo = pulsado;
        if (pulsado && estado == Estado.JUGANDO) {
            jugador.moverAbajo(ALTO);
            repaint();
        }
    }

    // ---------------------------------------------------------------
    // ACTUALIZACION (se ejecuta en cada tick del Timer)
    // ---------------------------------------------------------------

    /**
     * Avanza el juego un paso. Se ejecuta en cada tick del temporizador: mueve
     * al jugador y a los enemigos, comprueba las colisiones y repinta. No hace
     * nada si la partida no está en estado {@link Estado#JUGANDO}.
     */
    private void actualizarJuego() {
        if (estado != Estado.JUGANDO) {
            return;
        }

        moverJugador();

        for (Enemigo enemigo : enemigos) {
            enemigo.moverAutomaticamente(ANCHO, ALTO);
        }

        comprobarColisiones();
        repaint();
    }

    /**
     * Mueve al jugador un paso en cada una de las direcciones cuyo botón
     * esté pulsado en este momento.
     */
    private void moverJugador() {
        if (izquierda) {
            jugador.moverIzquierda();
        }
        if (derecha) {
            jugador.moverDerecha(ANCHO);
        }
        if (arriba) {
            jugador.moverArriba();
        }
        if (abajo) {
            jugador.moverAbajo(ALTO);
        }
    }

    /**
     * Aplica las reglas del juego según las colisiones del jugador.
     * <ul>
     *   <li>Con la moneda: suma un punto, la moneda reaparece y, si se llega a
     *       los puntos necesarios, se gana. Cada cierto número de puntos
     *       aparece un enemigo más (dificultad progresiva).</li>
     *   <li>Con un enemigo: se pierde una vida y el enemigo reaparece lejos;
     *       si no quedan vidas, se pierde la partida.</li>
     * </ul>
     */
    private void comprobarColisiones() {
        // Jugador con la moneda: suma un punto
        if (jugador.colisionaCon(moneda)) {
            puntos++;
            moneda.reaparecerLejosDe(jugador, ANCHO, ALTO, aleatorio);

            if (puntos >= PUNTOS_PARA_GANAR) {
                terminar(Estado.VICTORIA);
                return;
            }
            // Dificultad progresiva
            if (puntos % PUNTOS_POR_ENEMIGO_NUEVO == 0 && enemigos.size() < MAX_ENEMIGOS) {
                anadirEnemigo();
            }
        }

        // Jugador con un enemigo: pierde una vida y el enemigo reaparece lejos
        for (Enemigo enemigo : enemigos) {
            if (jugador.colisionaCon(enemigo)) {
                vidas--;
                enemigo.reaparecerLejosDe(jugador, ANCHO, ALTO, aleatorio);

                if (vidas <= 0) {
                    terminar(Estado.DERROTA);
                    return;
                }
            }
        }
    }

    /**
     * Termina la partida: guarda el resultado, suelta todas las direcciones
     * y detiene el temporizador.
     *
     * @param resultado estado final, {@link Estado#VICTORIA} o {@link Estado#DERROTA}
     */
    private void terminar(Estado resultado) {
        estado = resultado;
        izquierda = derecha = arriba = abajo = false;
        temporizador.stop();
    }

    // ---------------------------------------------------------------
    // DIBUJO: solo representa el estado actual, no lo modifica
    // ---------------------------------------------------------------

    /**
     * Dibuja la escena: la moneda, los enemigos, el jugador, el marcador y,
     * según el estado, el mensaje que corresponda (bienvenida, pausa, victoria
     * o derrota). Solo representa el estado actual, no lo modifica.
     *
     * @param g contexto gráfico proporcionado por Swing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        moneda.dibujar(g2);
        for (Enemigo enemigo : enemigos) {
            enemigo.dibujar(g2);
        }
        jugador.dibujar(g2);

        dibujarMarcador(g2);

        switch (estado) {
            case INICIO:
                dibujarMensaje(g2, "INVASORES",
                        "Recoge " + PUNTOS_PARA_GANAR + " monedas y esquiva a los enemigos",
                        "Pulsa \"Jugar\" para empezar");
                break;
            case PAUSA:
                dibujarMensaje(g2, "PAUSA", "Pulsa \"Pausa / Reanudar\" para continuar", null);
                break;
            case VICTORIA:
                dibujarMensaje(g2, "¡HAS GANADO!", "Puntos: " + puntos,
                        "Pulsa \"Reiniciar\" para jugar otra vez");
                break;
            case DERROTA:
                dibujarMensaje(g2, "FIN DEL JUEGO", "Puntos: " + puntos,
                        "Pulsa \"Reiniciar\" para jugar otra vez");
                break;
            default:
                break;
        }
    }

    /**
     * Dibuja el marcador: los puntos arriba a la izquierda y las vidas
     * arriba a la derecha.
     *
     * @param g2 contexto gráfico sobre el que se dibuja
     */
    private void dibujarMarcador(Graphics2D g2) {
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.setColor(Color.DARK_GRAY);
        g2.drawString("Puntos: " + puntos + " / " + PUNTOS_PARA_GANAR, 12, 22);

        String textoVidas = "Vidas: " + vidas;
        int anchoTexto = g2.getFontMetrics().stringWidth(textoVidas);
        g2.drawString(textoVidas, ANCHO - anchoTexto - 12, 22);
    }

    /**
     * Dibuja una capa oscura semitransparente con un título y hasta dos
     * líneas de texto centradas.
     *
     * @param g2     contexto gráfico sobre el que se dibuja
     * @param titulo título grande del mensaje
     * @param linea1 primera línea de texto, o {@code null} para omitirla
     * @param linea2 segunda línea de texto, o {@code null} para omitirla
     */
    private void dibujarMensaje(Graphics2D g2, String titulo, String linea1, String linea2) {
        g2.setColor(new Color(0, 0, 0, 160));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 38));
        dibujarCentrado(g2, titulo, ALTO / 2 - 20);

        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        if (linea1 != null) {
            dibujarCentrado(g2, linea1, ALTO / 2 + 18);
        }
        if (linea2 != null) {
            dibujarCentrado(g2, linea2, ALTO / 2 + 46);
        }
    }

    /**
     * Dibuja un texto centrado horizontalmente en el panel.
     *
     * @param g2    contexto gráfico sobre el que se dibuja
     * @param texto texto a dibujar
     * @param y     coordenada vertical de la línea base del texto
     */
    private void dibujarCentrado(Graphics2D g2, String texto, int y) {
        int anchoTexto = g2.getFontMetrics().stringWidth(texto);
        g2.drawString(texto, (getWidth() - anchoTexto) / 2, y);
    }
}
