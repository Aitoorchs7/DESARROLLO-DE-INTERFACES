package aula;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 1: positivos, negativos, cero, divisor cero y división entera 7/2 = 3.
class CalculadoraTest {

    private final Calculadora c = new Calculadora();

    @ParameterizedTest
    @CsvSource({"4,6,10", "-3,-5,-8", "-2,8,6", "0,0,0", "0,5,5"})
    void sumar(int a, int b, int esperado) {
        assertEquals(esperado, c.sumar(a, b));
    }

    @ParameterizedTest
    @CsvSource({"8,3,5", "3,8,-5", "-4,-4,0", "0,7,-7"})
    void restar(int a, int b, int esperado) {
        assertEquals(esperado, c.restar(a, b));
    }

    @ParameterizedTest
    @CsvSource({"3,4,12", "-3,4,-12", "-3,-4,12", "0,99,0"})
    void multiplicar(int a, int b, int esperado) {
        assertEquals(esperado, c.multiplicar(a, b));
    }

    @ParameterizedTest
    @CsvSource({"10,2,5", "7,2,3", "-7,2,-3", "0,5,0", "1,2,0"})
    void dividirEntera(int a, int b, int esperado) {
        assertEquals(esperado, c.dividir(a, b));
    }

    @Test
    void dividirPorCero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> c.dividir(10, 0));
        assertEquals("Divisor cero", ex.getMessage());
    }

    @Test
    void dividirCeroEntreCeroTambienFalla() {
        assertThrows(IllegalArgumentException.class, () -> c.dividir(0, 0));
    }
}
