import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal del videojuego "Invasores".
 * <p>
 * Contiene el escenario ({@link PanelJuego}) y, debajo, los botones de
 * control: cuatro flechas de movimiento y los botones "Jugar",
 * "Pausa / Reanudar" y "Reiniciar". No se usa el teclado: todo se maneja
 * con botones.
 * </p>
 *
 * @author Aitor Chicano Sellés
 * @version 1.0
 * @see PanelJuego
 */
public class Juego extends JFrame {

    /** Escenario donde transcurre la partida; los botones actúan sobre él. */
    private final PanelJuego escenario;

    /**
     * Construye y muestra la ventana: crea el escenario, añade los paneles de
     * botones, ajusta el tamaño, la centra en pantalla y la hace visible.
     */
    public Juego() {
        setTitle("Invasores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ESCENARIO
        escenario = new PanelJuego();
        add(escenario, BorderLayout.CENTER);

        // BOTONES (debajo del escenario)
        JPanel controles = new JPanel(new GridLayout(2, 1));
        controles.add(crearPanelFlechas());
        controles.add(crearPanelPartida());
        add(controles, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    /**
     * Crea la fila con las cuatro flechas de movimiento.
     *
     * @return panel con los botones izquierda, arriba, abajo y derecha
     */
    private JPanel crearPanelFlechas() {
        JPanel panel = new JPanel(new FlowLayout());

        panel.add(new BotonIzquierda(escenario));
        panel.add(new BotonArriba(escenario));
        panel.add(new BotonAbajo(escenario));
        panel.add(new BotonDerecha(escenario));

        return panel;
    }

    /**
     * Crea la fila con los botones de control de la partida: jugar, pausar o
     * reanudar, y reiniciar.
     *
     * @return panel con los botones de la partida y sus acciones ya asociadas
     */
    private JPanel crearPanelPartida() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton jugar = new JButton("Jugar");
        JButton pausa = new JButton("Pausa / Reanudar");
        JButton reiniciar = new JButton("Reiniciar");

        jugar.addActionListener(e -> escenario.iniciar());
        pausa.addActionListener(e -> escenario.alternarPausa());
        reiniciar.addActionListener(e -> escenario.reiniciar());

        panel.add(jugar);
        panel.add(pausa);
        panel.add(reiniciar);

        return panel;
    }

    /**
     * Punto de entrada del programa. Crea la ventana en el hilo de eventos de
     * Swing.
     *
     * @param args argumentos de la línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Juego());
    }
}
