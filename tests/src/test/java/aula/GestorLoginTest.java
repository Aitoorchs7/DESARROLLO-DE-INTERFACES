package aula;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 7: bloqueo tras 3 fallos consecutivos, reinicio con acierto, cierre de sesión.
class GestorLoginTest {

    private GestorLogin login;

    @BeforeEach
    void preparar() { login = new GestorLogin("secreta"); }

    @Test
    void estadoInicial() {
        assertFalse(login.isSesionIniciada());
        assertFalse(login.isBloqueada());
        assertEquals(0, login.getFallos());
    }

    @Test
    void accesoCorrecto() {
        assertTrue(login.intentar("secreta"));
        assertTrue(login.isSesionIniciada());
    }

    @Test
    void unFalloNoBloquea() {
        assertFalse(login.intentar("mal"));
        assertEquals(1, login.getFallos());
        assertFalse(login.isBloqueada());
    }

    @Test
    void dosFallosSiguenSinBloquear() {   // un intento ANTES del límite
        login.intentar("a");
        login.intentar("b");
        assertFalse(login.isBloqueada());
        assertTrue(login.intentar("secreta"));
    }

    @Test
    void tresFallosBloquean() {           // justo en el límite
        login.intentar("a");
        login.intentar("b");
        login.intentar("c");
        assertTrue(login.isBloqueada());
    }

    @Test
    void cuentaBloqueadaRechazaLaClaveCorrecta() {
        login.intentar("a");
        login.intentar("b");
        login.intentar("c");
        assertFalse(login.intentar("secreta"));
        assertFalse(login.isSesionIniciada());
    }

    @Test
    void accesoCorrectoReiniciaLosFallos() {
        login.intentar("a");
        login.intentar("b");
        assertTrue(login.intentar("secreta"));
        assertEquals(0, login.getFallos());
        login.intentar("c");
        login.intentar("d");              // 2 fallos nuevos: NO son 4 acumulados
        assertFalse(login.isBloqueada());
    }

    @Test
    void cerrarSesion() {
        login.intentar("secreta");
        login.cerrarSesion();
        assertFalse(login.isSesionIniciada());
        assertFalse(login.isBloqueada());
    }

    @Test
    void cerrarSesionNoDesbloquea() {
        login.intentar("a");
        login.intentar("b");
        login.intentar("c");
        login.cerrarSesion();
        assertTrue(login.isBloqueada());
    }

    @Test
    void claveNulaCuentaComoFallo() {
        assertFalse(login.intentar(null));
        assertEquals(1, login.getFallos());
    }

    @Test
    void constructorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new GestorLogin(""));
        assertThrows(IllegalArgumentException.class, () -> new GestorLogin(null));
    }
}
