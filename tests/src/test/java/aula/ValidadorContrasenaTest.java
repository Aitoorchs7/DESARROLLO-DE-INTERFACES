package aula;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 4: cada contraseña inválida incumple UNA sola condición.
class ValidadorContrasenaTest {

    @Test
    void valida() {
        assertTrue(ValidadorContrasena.esValida("Abcdef12"));
    }

    @Test
    void fronteraLongitud() {
        assertFalse(ValidadorContrasena.esValida("Abcde12"));   // 7: falla solo la longitud
        assertTrue(ValidadorContrasena.esValida("Abcdef12"));   // 8: justo en el límite
    }

    @Test
    void soloFallaMayuscula() {
        assertFalse(ValidadorContrasena.esValida("abcdef12"));
    }

    @Test
    void soloFallaMinuscula() {
        assertFalse(ValidadorContrasena.esValida("ABCDEF12"));
    }

    @Test
    void soloFallaDigito() {
        assertFalse(ValidadorContrasena.esValida("Abcdefgh"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Abcd ef12", " Abcdef12", "Abcdef12 "})
    void soloFallaEspacio(String clave) {
        assertFalse(ValidadorContrasena.esValida(clave));
    }

    @Test
    void nullYVacia() {
        assertFalse(ValidadorContrasena.esValida(null));
        assertFalse(ValidadorContrasena.esValida(""));
    }
}
