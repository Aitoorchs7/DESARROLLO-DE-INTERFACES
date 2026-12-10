package aula;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 3: negativos, repetidos, orden y longitud; assertArrayEquals para invertir.
class UtilidadesArraysTest {

    @Test
    void maximo() {
        assertEquals(9, UtilidadesArrays.maximo(new int[]{3, 9, 2}));
        assertEquals(-1, UtilidadesArrays.maximo(new int[]{-5, -1, -7}));   // todos negativos
        assertEquals(4, UtilidadesArrays.maximo(new int[]{4, 4, 4}));       // repetidos
        assertEquals(7, UtilidadesArrays.maximo(new int[]{7}));             // un elemento
    }

    @Test
    void media() {
        assertEquals(2.0, UtilidadesArrays.media(new int[]{1, 2, 3}), 0.001);
        assertEquals(2.5, UtilidadesArrays.media(new int[]{1, 2, 3, 4}), 0.001);  // decimal
        assertEquals(-2.0, UtilidadesArrays.media(new int[]{-1, -3}), 0.001);
    }

    @Test
    void maximoYMediaRechazanVacio() {
        assertThrows(IllegalArgumentException.class, () -> UtilidadesArrays.maximo(new int[]{}));
        assertThrows(IllegalArgumentException.class, () -> UtilidadesArrays.media(new int[]{}));
    }

    @Test
    void contarPares() {
        assertEquals(2, UtilidadesArrays.contarPares(new int[]{1, 2, 3, 4}));
        assertEquals(0, UtilidadesArrays.contarPares(new int[]{1, 3, 5}));
        assertEquals(3, UtilidadesArrays.contarPares(new int[]{0, -2, -4}));  // cero y negativos pares
        assertEquals(0, UtilidadesArrays.contarPares(new int[]{}));
    }

    @Test
    void invertirCambiaOrdenYConservaLongitud() {
        int[] original = {1, 2, 3, 4};
        int[] resultado = UtilidadesArrays.invertir(original);
        assertArrayEquals(new int[]{4, 3, 2, 1}, resultado);
        assertEquals(original.length, resultado.length);
        assertArrayEquals(new int[]{1, 2, 3, 4}, original);   // el original no se toca
    }

    @Test
    void invertirCasosEspeciales() {
        assertArrayEquals(new int[]{}, UtilidadesArrays.invertir(new int[]{}));
        assertArrayEquals(new int[]{5}, UtilidadesArrays.invertir(new int[]{5}));
        assertArrayEquals(new int[]{2, 2, 1}, UtilidadesArrays.invertir(new int[]{1, 2, 2}));
    }
}
