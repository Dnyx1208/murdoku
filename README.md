# Murdoku

Murdoku es un juego de lógica para consola desarrollado en Java. El objetivo es colocar a siete personajes en un tablero de 7 × 7 casillas, utilizando las pistas del caso y respetando las restricciones de colocación, hasta descubrir quién es el asesino.

## Características

- Tablero de 7 filas y 7 columnas.
- Escenario dividido en cuatro zonas: picnic, jardín, estanque y cenador.
- Elementos del escenario representados mediante símbolos.
- Colocación y retirada de personajes mediante su inicial.
- Representación visual de las zonas mediante colores en la consola.
- Pistas narrativas que ayudan a deducir la posición de los personajes.
- Comprobación de las condiciones necesarias para resolver el caso.

## Personajes y pistas

Los siete personajes que participan en el caso son:

| Personaje | Inicial | Pista |
|---|:---:|---|
| Avery | A | Estaba sobre una alfombra. |
| Bruno | B | Estaba sentado en una silla en el cenador. |
| Christian | C | Estaba en la zona de picnic. |
| Daphne | D | Estaba junto a unas flores y junto a un árbol. |
| Ethan | E | Estaba sentado en una silla. |
| Fabian | F | Estaba en el estanque, al norte de Ethan. |
| Vicky | V | Estaba sola con el asesino. |

## Tablero y símbolos

El escenario se define mediante matrices que almacenan los elementos fijos y la zona a la que pertenece cada casilla. Las zonas se distinguen con colores en la consola.

| Símbolo | Elemento |
|:---:|---|
| `.` | Casilla vacía |
| `S` | Silla |
| `=` | Alfombra |
| `T` | Árbol |
| `*` | Flores |
| `P` | Piedra |
| `M` | Mesa |
| `X` | Casilla no disponible por la restricción de fila o columna |

Según el método `esTransitable`, los personajes pueden colocarse en casillas vacías, sillas o alfombras. Los demás elementos del escenario no son transitables.

## Cómo jugar

Al iniciar el programa se muestra el tablero original y, a continuación, aparece el menú de acciones:

1. **Colocar un personaje:** se introduce la inicial del personaje y las coordenadas de la casilla donde se quiere situar.
2. **Retirar un personaje:** se introduce la inicial del personaje que se desea retirar.
3. **Intentar ganar:** opción prevista para comprobar la solución del caso.

Después de las acciones se contempla mostrar el tablero actualizado, incluidas las `X` que representan las casillas afectadas por las restricciones de fila y columna.

## Condiciones para resolver el caso

La comprobación de la solución se realiza en el método `finalizarPartida()`. De acuerdo con el código, deben cumplirse estas condiciones:

- Los siete personajes deben estar colocados.
- Fabian debe encontrarse al norte de Ethan.
- Vicky debe compartir su zona con una única persona más: el asesino.

Cuando se cumplen las condiciones comprobadas, el programa identifica al otro personaje que se encuentra en la zona de Vicky y lo muestra como el asesino.

## Diagrama de flujo

El siguiente diagrama representa el flujo previsto del juego: mostrar el tablero y las pistas, elegir una acción, colocar o retirar personajes y comprobar las condiciones para intentar resolver el caso.

![Diagrama de flujo de Murdoku](diagrama-flujo-murdoku.webp)

## Requisitos

- Java JDK instalado.
- Un entorno de desarrollo compatible con Java, como Apache NetBeans, o un terminal para compilar y ejecutar el programa.

## Ejecución

El archivo principal contiene la clase `Murdoku` y el método `main`.

Desde un terminal, situado en la carpeta donde se encuentra `Murdoku.java`, se puede compilar y ejecutar con:

```bash
javac Murdoku.java
java Murdoku
```

## Estructura del proyecto

```text
Murdoku/
├── Murdoku.java
├── README.md
└── diagrama-flujo-murdoku.webp
```

## Estado del desarrollo

El código incluye la definición del tablero, las zonas, los elementos del escenario, los personajes, las pistas y los métodos principales para mostrar el tablero, colocar y retirar personajes y comprobar la solución.

El menú y algunas comprobaciones todavía requieren completar o revisar su implementación para que el comportamiento real coincida completamente con el flujo del diagrama. En particular, la opción de intentar ganar debe llamar a `finalizarPartida()`, y conviene revisar la actualización del estado de los personajes colocados y el bucle del menú.
