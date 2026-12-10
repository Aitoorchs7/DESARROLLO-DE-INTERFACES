package aula;

import java.util.LinkedHashMap;
import java.util.Map;

/*
 * ARCHIVO DE EJERCICIOS (apuntes JUnit 5, página 40).
 *
 * Java solo permite UNA clase "public" por archivo (la que se llama igual que el
 * archivo: Calculadora). Las demás clases se declaran sin "public" (visibilidad de
 * paquete) y se pueden usar desde cualquier clase del paquete "aula", incluidos los tests.
 *
 * Todas las clases de aquí son LÓGICA DE NEGOCIO: no usan Swing, así que sus
 * pruebas no necesitan el EDT. Los tests están en src/test/java/aula.
 *
 * Convención: cuando un dato es inválido se lanza IllegalArgumentException
 * (el "contrato" que luego comprobamos con assertThrows).
 */

// =====================================================================
// EJERCICIO 1 · Calculadora (nivel 2/10)
// Las cuatro operaciones básicas. dividir es la única con una regla especial.
// =====================================================================
public class Calculadora {

    // Suma. Con int, a + b puede desbordar (overflow) si se superan ±2.147.483.647.
    public int sumar(int a, int b) { return a + b; }

    public int restar(int a, int b) { return a - b; }

    public int multiplicar(int a, int b) { return a * b; }

    // División ENTERA: 7 / 2 = 3 (se descarta la parte decimal, no se redondea).
    // Dividir entre cero se rechaza explícitamente con una excepción con mensaje.
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cero");
        }
        return a / b;
    }
}

// =====================================================================
// EJERCICIO 2 · Utilidades de texto (nivel 3/10)
// Cuatro métodos estáticos sobre String. Se llaman como UtilidadesTexto.invertir("hola").
// Contrato elegido:
//   - null  -> IllegalArgumentException (en todos los métodos)
//   - ""    -> 0 vocales, "" al invertir, palíndromo = true, 0 palabras
// =====================================================================
class UtilidadesTexto {

    // Rechaza null en un único sitio para no repetir el if en cada método.
    private static void exigirNoNulo(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Texto nulo");
        }
    }

    // Cuenta a, e, i, o, u (mayúsculas o minúsculas). Las vocales con tilde también cuentan.
    public static int contarVocales(String s) {
        exigirNoNulo(s);
        int total = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouáéíóúü".indexOf(c) >= 0) {
                total++;
            }
        }
        return total;
    }

    // Devuelve el texto al revés. StringBuilder.reverse() hace el trabajo.
    public static String invertir(String s) {
        exigirNoNulo(s);
        return new StringBuilder(s).reverse().toString();
    }

    // Palíndromo = se lee igual al derecho y al revés. Se ignoran mayúsculas y espacios,
    // así "Anita lava la tina" es palíndromo. Los signos de puntuación NO se ignoran.
    public static boolean esPalindromo(String s) {
        exigirNoNulo(s);
        String limpio = s.toLowerCase().replace(" ", "");
        return limpio.equals(new StringBuilder(limpio).reverse().toString());
    }

    // Cuenta palabras separadas por uno o varios espacios. strip() quita espacios de los
    // extremos; "\\s+" es una expresión regular que significa "uno o más espacios".
    public static int contarPalabras(String s) {
        exigirNoNulo(s);
        String limpio = s.strip();
        return limpio.isEmpty() ? 0 : limpio.split("\\s+").length;
    }
}

// =====================================================================
// EJERCICIO 3 · Arrays (nivel 4/10)
// maximo y media rechazan arrays vacíos (no existe máximo ni media de nada).
// contarPares e invertir sí aceptan arrays vacíos (0 pares / array vacío).
// =====================================================================
class UtilidadesArrays {

    private static void exigirNoVacio(int[] datos) {
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("Array vacio");
        }
    }

    // Recorre el array guardando el mayor visto. Funciona con negativos porque
    // empieza en datos[0] y no en 0.
    public static int maximo(int[] datos) {
        exigirNoVacio(datos);
        int max = datos[0];
        for (int n : datos) {
            if (n > max) max = n;
        }
        return max;
    }

    // Media aritmética. Se suma en double para no perder los decimales.
    public static double media(int[] datos) {
        exigirNoVacio(datos);
        double suma = 0;
        for (int n : datos) suma += n;
        return suma / datos.length;
    }

    // n % 2 == 0 es par. Ojo: en Java -4 % 2 == 0 (par) y -3 % 2 == -1 (por eso se compara con 0).
    public static int contarPares(int[] datos) {
        if (datos == null) throw new IllegalArgumentException("Array nulo");
        int pares = 0;
        for (int n : datos) {
            if (n % 2 == 0) pares++;
        }
        return pares;
    }

    // Devuelve un array NUEVO invertido; no modifica el original (es más seguro).
    public static int[] invertir(int[] datos) {
        if (datos == null) throw new IllegalArgumentException("Array nulo");
        int[] resultado = new int[datos.length];
        for (int i = 0; i < datos.length; i++) {
            resultado[i] = datos[datos.length - 1 - i];
        }
        return resultado;
    }
}

// =====================================================================
// EJERCICIO 4 · Validador de contraseñas (nivel 5/10)
// Reglas: >= 8 caracteres, 1 mayúscula, 1 minúscula, 1 dígito y ningún espacio.
// Se comprueba cada regla por separado para poder escribir un test que
// incumpla UNA sola condición cada vez (así sabemos cuál regla falla).
// =====================================================================
class ValidadorContrasena {

    public static boolean esValida(String clave) {
        if (clave == null) return false;
        return longitudSuficiente(clave) && tieneMayuscula(clave)
                && tieneMinuscula(clave) && tieneDigito(clave) && sinEspacios(clave);
    }

    static boolean longitudSuficiente(String c) { return c.length() >= 8; }

    // chars() da un flujo de caracteres; anyMatch es true si ALGUNO cumple la condición.
    static boolean tieneMayuscula(String c) { return c.chars().anyMatch(Character::isUpperCase); }

    static boolean tieneMinuscula(String c) { return c.chars().anyMatch(Character::isLowerCase); }

    static boolean tieneDigito(String c) { return c.chars().anyMatch(Character::isDigit); }

    static boolean sinEspacios(String c) { return c.chars().noneMatch(Character::isWhitespace); }
}

// =====================================================================
// EJERCICIO 5 · Producto y stock (nivel 5/10)
// Objeto con ESTADO (nombre, precio, stock) que cambia con sus métodos.
// Los métodos void (aumentarStock, aplicarDescuento) se prueban mirando el estado después.
// Regla clave: vender sin stock suficiente devuelve false y NO modifica nada.
// =====================================================================
class Producto {
    private final String nombre;
    private double precio;   // euros
    private int stock;       // unidades

    public Producto(String nombre, double precio, int stock) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre vacio");
        if (!Double.isFinite(precio) || precio < 0) throw new IllegalArgumentException("Precio incorrecto");
        if (stock < 0) throw new IllegalArgumentException("Stock incorrecto");
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    // Reponer mercancía: cantidad no positiva = error (no tiene sentido "reponer 0 o -3").
    public void aumentarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad incorrecta");
        stock += cantidad;
    }

    // Devuelve true si se vendió; false si no hay stock (y el stock queda igual).
    public boolean vender(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad incorrecta");
        if (cantidad > stock) return false;
        stock -= cantidad;
        return true;
    }

    // Descuento en porcentaje (0-100) sobre el precio actual. 100 deja el precio en 0.
    public void aplicarDescuento(double porcentaje) {
        if (!Double.isFinite(porcentaje) || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Descuento incorrecto");
        }
        precio = precio * (1 - porcentaje / 100);
    }

    // Valor de todo el stock almacenado = precio x unidades.
    public double valorTotalStock() { return precio * stock; }
}

// =====================================================================
// EJERCICIO 6 · Alumno (nivel 6/10)
// Guarda un array de notas válidas (0 a 10) y calcula estadísticas.
// Frontera importante: 5 es APROBADO (nota >= 5); 4.99 es suspenso.
// Contrato sin notas: media y máximo lanzan excepción;
//   aprobados/suspendidos = 0 y todosAprobados = false
//   (decisión: "todos aprobados" sin ninguna nota no se considera cierto).
// =====================================================================
class Alumno {
    private final double[] notas;

    public Alumno(double[] notas) {
        if (notas == null) throw new IllegalArgumentException("Notas nulas");
        for (double n : notas) {
            if (Double.isNaN(n) || n < 0 || n > 10) {
                throw new IllegalArgumentException("Nota fuera de rango: " + n);
            }
        }
        // clone(): copia defensiva; si quien nos pasó el array lo cambia después, no nos afecta.
        this.notas = notas.clone();
    }

    private void exigirNotas() {
        if (notas.length == 0) throw new IllegalStateException("Sin notas");
    }

    public double media() {
        exigirNotas();
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    public double maximo() {
        exigirNotas();
        double max = notas[0];
        for (double n : notas) if (n > max) max = n;
        return max;
    }

    public int aprobados() {
        int total = 0;
        for (double n : notas) if (n >= 5) total++;   // >= : el 5 aprueba
        return total;
    }

    public int suspendidos() { return notas.length - aprobados(); }

    public boolean todosAprobados() { return notas.length > 0 && suspendidos() == 0; }
}

// =====================================================================
// EJERCICIO 7 · Login (nivel 7/10)
// MÁQUINA DE ESTADOS: la cuenta puede estar "sin sesión", "con sesión" o "bloqueada".
//   - 3 intentos incorrectos CONSECUTIVOS bloquean la cuenta.
//   - Un acceso correcto reinicia el contador de fallos.
//   - Una cuenta bloqueada rechaza incluso la contraseña correcta.
// =====================================================================
class GestorLogin {
    static final int MAX_INTENTOS = 3;

    private final String claveCorrecta;
    private int fallos = 0;
    private boolean bloqueada = false;
    private boolean sesionIniciada = false;

    public GestorLogin(String claveCorrecta) {
        if (claveCorrecta == null || claveCorrecta.isEmpty()) {
            throw new IllegalArgumentException("Clave vacia");
        }
        this.claveCorrecta = claveCorrecta;
    }

    // true si el acceso es correcto. Cualquier otro caso devuelve false.
    public boolean intentar(String clave) {
        if (bloqueada) return false;               // bloqueada: ni se mira la clave
        if (claveCorrecta.equals(clave)) {
            fallos = 0;                            // el acierto "perdona" los fallos anteriores
            sesionIniciada = true;
            return true;
        }
        fallos++;
        if (fallos >= MAX_INTENTOS) bloqueada = true;
        return false;
    }

    public void cerrarSesion() { sesionIniciada = false; }

    public boolean isSesionIniciada() { return sesionIniciada; }
    public boolean isBloqueada() { return bloqueada; }
    public int getFallos() { return fallos; }
}

// =====================================================================
// EJERCICIO 8 · Carrito de compra (nivel 8/10)
// Añade y elimina productos controlando el stock real del Producto:
//   - añadir() descuenta stock (reserva); si no hay suficiente devuelve false y no cambia nada.
//   - eliminar() devuelve al stock lo que había en el carrito.
//   - total(): suma precio x cantidad; desde 100 EUR (inclusive) se aplica 10 % de descuento.
// El umbral EXACTO (100,00 -> descuento) es el caso frontera que hay que probar.
// =====================================================================
class CarritoCompra {
    static final double UMBRAL_DESCUENTO = 100.0;
    static final double PORCENTAJE_DESCUENTO = 10.0;

    // LinkedHashMap conserva el orden de inserción. Clave = producto, valor = unidades.
    private final Map<Producto, Integer> lineas = new LinkedHashMap<>();

    public boolean anadir(Producto producto, int cantidad) {
        if (producto == null) throw new IllegalArgumentException("Producto nulo");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad incorrecta");
        if (!producto.vender(cantidad)) return false;       // sin stock: carrito intacto
        lineas.merge(producto, cantidad, Integer::sum);      // si ya estaba, suma las unidades
        return true;
    }

    // Quita el producto entero y devuelve su stock. false si no estaba en el carrito.
    public boolean eliminar(Producto producto) {
        Integer unidades = lineas.remove(producto);
        if (unidades == null) return false;
        producto.aumentarStock(unidades);
        return true;
    }

    public int unidades(Producto producto) { return lineas.getOrDefault(producto, 0); }

    public int numeroLineas() { return lineas.size(); }

    // Total SIN descuento.
    public double subtotal() {
        double suma = 0;
        for (Map.Entry<Producto, Integer> e : lineas.entrySet()) {
            suma += e.getKey().getPrecio() * e.getValue();
        }
        return suma;
    }

    // Total final: aplica el 10 % si el subtotal alcanza el umbral.
    public double total() {
        double sub = subtotal();
        return sub >= UMBRAL_DESCUENTO ? sub * (1 - PORCENTAJE_DESCUENTO / 100) : sub;
    }
}
