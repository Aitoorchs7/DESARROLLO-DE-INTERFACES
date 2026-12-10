package aula;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 2: cuatro casos (o más) por método, incluyendo cadena vacía y null.
class UtilidadesTextoTest {

    @ParameterizedTest
    @CsvSource({"hola,2", "AEIOU,5", "xyz,0", "Murciélago,5"})
    void contarVocales(String texto, int esperado) {
        assertEquals(esperado, UtilidadesTexto.contarVocales(texto));
    }

    @Test
    void contarVocalesVacioYNull() {
        assertEquals(0, UtilidadesTexto.contarVocales(""));
        assertThrows(IllegalArgumentException.class, () -> UtilidadesTexto.contarVocales(null));
    }

    @ParameterizedTest
    @CsvSource({"hola,aloh", "a,a", "ab cd,dc ba", "12345,54321"})
    void invertir(String texto, String esperado) {
        assertEquals(esperado, UtilidadesTexto.invertir(texto));
    }

    @Test
    void invertirVacioYNull() {
        assertEquals("", UtilidadesTexto.invertir(""));
        assertThrows(IllegalArgumentException.class, () -> UtilidadesTexto.invertir(null));
    }

    @ParameterizedTest
    @CsvSource({"radar,true", "Anita lava la tina,true", "RaDaR,true", "hola,false", "ab,false"})
    void esPalindromo(String texto, boolean esperado) {
        assertEquals(esperado, UtilidadesTexto.esPalindromo(texto));
    }

    @Test
    void palindromoVacioYNull() {
        assertTrue(UtilidadesTexto.esPalindromo(""));
        assertThrows(IllegalArgumentException.class, () -> UtilidadesTexto.esPalindromo(null));
    }

    @ParameterizedTest
    @CsvSource({"hola mundo,2", "'  muchos   espacios  aqui ',3", "solo,1", "'   ',0"})
    void contarPalabras(String texto, int esperado) {
        assertEquals(esperado, UtilidadesTexto.contarPalabras(texto));
    }

    @Test
    void contarPalabrasVacioYNull() {
        assertEquals(0, UtilidadesTexto.contarPalabras(""));
        assertThrows(IllegalArgumentException.class, () -> UtilidadesTexto.contarPalabras(null));
    }
}
