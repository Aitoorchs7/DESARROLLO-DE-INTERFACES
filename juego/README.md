# Invasores

Videojuego de escritorio hecho con **Java Swing** para la asignatura de Desarrollo de Interfaces (2.º DAM).
Manejas a un personaje con botones en pantalla (sin teclado), recoges monedas y esquivas a los enemigos que rebotan por el escenario.

## Cómo se juega

- **Objetivo:** recoger **10 monedas**.
- **Vidas:** empiezas con **3**. Cada vez que un enemigo te toca pierdes una y el enemigo reaparece lejos de ti.
- **Dificultad progresiva:** empiezas con 2 enemigos y cada 3 puntos aparece uno nuevo (máximo 5).
- **Fin de partida:** ganas al llegar a 10 puntos y pierdes al quedarte sin vidas.

### Controles

| Botón | Acción |
|-------|--------|
| ← ↑ ↓ → | Mueven al jugador mientras se mantienen pulsados |
| **Jugar** | Empieza la partida desde la pantalla de bienvenida |
| **Pausa / Reanudar** | Detiene o reanuda la partida |
| **Reiniciar** | Empieza una partida nueva en cualquier momento |

## Requisitos

- **JDK 17** o superior
- **Maven 3.6** o superior (solo si quieres compilar con Maven o regenerar el Javadoc)

## Ejecutar el juego

Desde la carpeta `juego/`:

```bash
mvn compile
java -cp target/classes Juego
```

Sin Maven, también se puede compilar a mano:

```bash
javac -d out src/*.java
java -cp out Juego
```

## Documentación (Javadoc)

Todas las clases, atributos y métodos (incluidos los privados) están documentados con Javadoc.
La documentación generada está en la carpeta [`docs/`](docs/). Para verla, abre [`docs/index.html`](docs/index.html) en el navegador.

Para regenerarla (se crea directamente en `docs/`, en la raíz del proyecto):

```bash
mvn javadoc:javadoc
```

La configuración está en el [`pom.xml`](pom.xml): el plugin `maven-javadoc-plugin` (3.6.2) con `<show>private</show>` para incluir los miembros privados.

## Estructura del proyecto

```
juego/
├── docs/          Javadoc generado
├── src/           Código fuente
├── pom.xml        Configuración de Maven y del plugin de Javadoc
└── README.md
```

### Clases

| Clase | Descripción |
|-------|-------------|
| `Juego` | Ventana principal (`JFrame`): contiene el escenario y los botones. Incluye el `main`. |
| `PanelJuego` | Escenario (`JPanel`): lleva la lógica de la partida, las colisiones y el dibujo. Usa un `Timer` de 16 ms. |
| `Estado` | Enumerado con los estados de la partida: `INICIO`, `JUGANDO`, `PAUSA`, `VICTORIA`, `DERROTA`. |
| `Entidad` | Clase abstracta base: posición, tamaño, colisiones y dibujo. |
| `Jugador` | Personaje controlado por el usuario. Hereda de `Entidad`. |
| `Enemigo` | Se mueve solo y rebota en los bordes. Hereda de `Entidad`. |
| `Moneda` | Objeto recogible que cambia de sitio al cogerlo. Hereda de `Entidad`. |
| `BotonDireccion` | Clase abstracta base de las flechas (avisa al pulsar y al soltar). |
| `BotonArriba`, `BotonAbajo`, `BotonIzquierda`, `BotonDerecha` | Flechas concretas. Heredan de `BotonDireccion`. |

### Diseño

El juego sigue el patrón: **botones → Timer actualiza → colisiones y reglas → `repaint` → dibujo**.
Las entidades solo guardan datos y saben dibujarse; el panel se encarga de moverlas, detectar colisiones y aplicar las reglas.

## Autor

Aitor Chicano Sellés — 2.º DAM
