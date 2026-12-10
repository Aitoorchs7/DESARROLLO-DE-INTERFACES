package aula;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

// Ejercicio 8: más de 15 casos, incluido el umbral exacto de 100 EUR,
// el estado tras operaciones rechazadas y pruebas parametrizadas.
class CarritoCompraTest {

    private CarritoCompra carrito;
    private Producto raton;     // 10 EUR, 10 uds
    private Producto monitor;   // 100 EUR, 2 uds

    @BeforeEach
    void preparar() {
        carrito = new CarritoCompra();
        raton = new Producto("Raton", 10.0, 10);
        monitor = new Producto("Monitor", 100.0, 2);
    }

    // 1-2
    @Test
    void carritoVacio() {
        assertEquals(0, carrito.numeroLineas());
        assertEquals(0.0, carrito.total(), 0.001);
    }

    @Test
    void anadirDescuentaStockYGuardaUnidades() {
        assertTrue(carrito.anadir(raton, 3));
        assertEquals(3, carrito.unidades(raton));
        assertEquals(7, raton.getStock());
    }

    // 3-4
    @Test
    void anadirDosVecesSumaUnidadesEnUnaSolaLinea() {
        carrito.anadir(raton, 2);
        carrito.anadir(raton, 3);
        assertEquals(5, carrito.unidades(raton));
        assertEquals(1, carrito.numeroLineas());
    }

    @Test
    void anadirSinStockSuficienteEsRechazado() {
        assertFalse(carrito.anadir(monitor, 3));
        assertEquals(0, carrito.numeroLineas());     // carrito intacto
        assertEquals(2, monitor.getStock());         // stock intacto
    }

    // 5-6
    @Test
    void anadirTodoElStockEsLaFrontera() {
        assertTrue(carrito.anadir(monitor, 2));
        assertEquals(0, monitor.getStock());
    }

    @Test
    void anadirCantidadInvalida() {
        assertThrows(IllegalArgumentException.class, () -> carrito.anadir(raton, 0));
        assertThrows(IllegalArgumentException.class, () -> carrito.anadir(raton, -1));
        assertThrows(IllegalArgumentException.class, () -> carrito.anadir(null, 1));
        assertEquals(10, raton.getStock());
        assertEquals(0, carrito.numeroLineas());
    }

    // 7-8
    @Test
    void eliminarDevuelveElStock() {
        carrito.anadir(raton, 4);
        assertTrue(carrito.eliminar(raton));
        assertEquals(10, raton.getStock());
        assertEquals(0, carrito.numeroLineas());
    }

    @Test
    void eliminarProductoQueNoEstaDevuelveFalse() {
        assertFalse(carrito.eliminar(raton));
        assertEquals(10, raton.getStock());          // no se inventa stock
    }

    // 9-10
    @Test
    void totalBajoElUmbralSinDescuento() {
        carrito.anadir(raton, 9);                    // 90 EUR
        assertEquals(90.0, carrito.total(), 0.001);
    }

    @Test
    void umbralExactoAplicaDescuento() {
        carrito.anadir(raton, 10);                   // 100,00 EUR exactos
        assertEquals(100.0, carrito.subtotal(), 0.001);
        assertEquals(90.0, carrito.total(), 0.001);
    }

    // 11-12
    @Test
    void justoPorDebajoDelUmbral() {
        Producto cafe = new Producto("Cafe", 99.99, 1);
        carrito.anadir(cafe, 1);
        assertEquals(99.99, carrito.total(), 0.001);
    }

    @Test
    void totalCombinandoProductos() {
        carrito.anadir(raton, 5);                    // 50
        carrito.anadir(monitor, 1);                  // 100  -> 150 - 10 % = 135
        assertEquals(150.0, carrito.subtotal(), 0.001);
        assertEquals(135.0, carrito.total(), 0.001);
    }

    // 13
    @Test
    void eliminarPuedeHacerPerderElDescuento() {
        carrito.anadir(raton, 5);
        carrito.anadir(monitor, 1);
        carrito.eliminar(monitor);
        assertEquals(50.0, carrito.total(), 0.001);
    }

    // 14
    @Test
    void operacionRechazadaNoAlteraElTotal() {
        carrito.anadir(raton, 2);
        carrito.anadir(monitor, 5);                  // rechazada
        assertEquals(20.0, carrito.total(), 0.001);
        assertEquals(1, carrito.numeroLineas());
    }

    // 15-19 (parametrizado: unidades de ratón -> total esperado, con el umbral en 10 uds)
    @ParameterizedTest
    @CsvSource({"1,10.0", "5,50.0", "9,90.0", "10,90.0"})
    void totalSegunUnidades(int unidades, double esperado) {
        carrito.anadir(raton, unidades);
        assertEquals(esperado, carrito.total(), 0.001);
    }

    // 20-21 (parametrizado: sin stock suficiente)
    @ParameterizedTest
    @CsvSource({"11", "50"})
    void masUnidadesQueStockSiempreRechaza(int unidades) {
        assertFalse(carrito.anadir(raton, unidades));
        assertEquals(10, raton.getStock());
    }
}
