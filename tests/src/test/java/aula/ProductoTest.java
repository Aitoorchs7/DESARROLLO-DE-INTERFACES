package aula;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 5: aumentar stock, vender, descuentos y valor del stock.
class ProductoTest {

    private Producto p;

    @BeforeEach
    void preparar() { p = new Producto("Raton", 10.0, 5); }   // estado limpio en cada test

    @Test
    void estadoInicial() {
        assertEquals("Raton", p.getNombre());
        assertEquals(10.0, p.getPrecio(), 0.001);
        assertEquals(5, p.getStock());
    }

    @Test
    void aumentarStock() {
        p.aumentarStock(3);
        assertEquals(8, p.getStock());
    }

    @Test
    void aumentarStockInvalido() {
        assertThrows(IllegalArgumentException.class, () -> p.aumentarStock(0));
        assertThrows(IllegalArgumentException.class, () -> p.aumentarStock(-1));
        assertEquals(5, p.getStock());
    }

    @Test
    void venderConStock() {
        assertTrue(p.vender(2));
        assertEquals(3, p.getStock());
    }

    @Test
    void venderTodoElStockEsLaFrontera() {
        assertTrue(p.vender(5));
        assertEquals(0, p.getStock());
    }

    @Test
    void venderSinStockDevuelveFalseYNoModifica() {
        assertFalse(p.vender(6));
        assertEquals(5, p.getStock());
    }

    @Test
    void venderCantidadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> p.vender(0));
        assertThrows(IllegalArgumentException.class, () -> p.vender(-2));
    }

    @Test
    void descuentos() {
        p.aplicarDescuento(20);
        assertEquals(8.0, p.getPrecio(), 0.001);
    }

    @Test
    void descuentoFronteras() {
        p.aplicarDescuento(0);
        assertEquals(10.0, p.getPrecio(), 0.001);
        p.aplicarDescuento(100);
        assertEquals(0.0, p.getPrecio(), 0.001);
    }

    @Test
    void descuentoFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> p.aplicarDescuento(-1));
        assertThrows(IllegalArgumentException.class, () -> p.aplicarDescuento(100.01));
        assertEquals(10.0, p.getPrecio(), 0.001);
    }

    @Test
    void valorTotalStock() {
        assertEquals(50.0, p.valorTotalStock(), 0.001);
        p.vender(2);
        assertEquals(30.0, p.valorTotalStock(), 0.001);
    }

    @Test
    void constructorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Producto("X", -1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Producto("X", 1, -1));
        assertThrows(IllegalArgumentException.class, () -> new Producto(" ", 1, 1));
    }
}
