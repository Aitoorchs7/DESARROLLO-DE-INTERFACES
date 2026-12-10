package aula;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 6: media, máximo, aprobados/suspendidos, frontera 5, vacío y fuera de rango.
class AlumnoTest {

    @Test
    void mediaYMaximo() {
        Alumno a = new Alumno(new double[]{4, 6, 8});
        assertEquals(6.0, a.media(), 0.001);
        assertEquals(8.0, a.maximo(), 0.001);
    }

    @Test
    void aprobadosYSuspendidos() {
        Alumno a = new Alumno(new double[]{2, 5, 7, 4.99});
        assertEquals(2, a.aprobados());
        assertEquals(2, a.suspendidos());
    }

    @ParameterizedTest
    @CsvSource({"4.99,0", "5,1", "5.01,1", "0,0", "10,1"})
    void fronteraDelCinco(double nota, int aprobadosEsperados) {
        assertEquals(aprobadosEsperados, new Alumno(new double[]{nota}).aprobados());
    }

    @Test
    void sinNotasMediaYMaximoLanzanExcepcion() {
        Alumno a = new Alumno(new double[]{});
        assertThrows(IllegalStateException.class, a::media);
        assertThrows(IllegalStateException.class, a::maximo);
        assertEquals(0, a.aprobados());
        assertEquals(0, a.suspendidos());
    }

    @Test
    void todosAprobados() {
        assertTrue(new Alumno(new double[]{5, 6, 10}).todosAprobados());
        assertFalse(new Alumno(new double[]{5, 4.9}).todosAprobados());
        assertFalse(new Alumno(new double[]{}).todosAprobados());   // contrato: sin notas = false
    }

    @ParameterizedTest
    @CsvSource({"-0.1", "10.1", "NaN"})
    void notaFueraDeRango(double nota) {
        assertThrows(IllegalArgumentException.class, () -> new Alumno(new double[]{5, nota}));
    }

    @Test
    void copiaDefensivaDelArray() {
        double[] datos = {5, 5};
        Alumno a = new Alumno(datos);
        datos[0] = 0;                       // cambiamos el array original...
        assertEquals(2, a.aprobados());     // ...y el alumno no se entera
    }
}
