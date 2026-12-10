
import java.util.Scanner;

public class Murdoku {

    static final int TAM = 7;

    // Identificadores de las zonas
    static final int PICNIC = 1;
    static final int JARDIN = 2;
    static final int ESTANQUE = 3;
    static final int CENADOR = 4;

    // Identificadores de los elementos
    static final int VACIO = 0;
    static final int SILLA = 1;
    static final int ALFOMBRA = 2;
    static final int ARBOL = 3;
    static final int FLORES = 4;
    static final int PIEDRA = 5;
    static final int MESA = 6;

    static Scanner teclado = new Scanner(System.in);

    // Tablero donde se colocan los personajes
    static char[][] tablero = new char[TAM][TAM];

    // Elementos fijos del escenario
    static int[][] elementos = {
        { 0, 1, 1, 0, 4, 0, 4 },
        { 3, 2, 2, 0, 0, 0, 4 },
        { 0, 0, 0, 0, 0, 0, 0 },
        { 0, 0, 0, 5, 0, 0, 3 },
        { 1, 0, 0, 0, 0, 0, 1 },
        { 0, 0, 0, 0, 0, 0, 1 },
        { 2, 2, 1, 0, 1, 6, 0 }
    };

    // Zona a la que pertenece cada casilla
    static int[][] zonas = {
        { 1, 1, 1, 1, 2, 2, 2 },
        { 1, 1, 1, 1, 2, 2, 2 },
        { 1, 1, 3, 3, 2, 2, 2 },
        { 1, 1, 3, 3, 3, 2, 2 },
        { 1, 1, 3, 3, 4, 4, 4 },
        { 1, 1, 1, 3, 4, 4, 4 },
        { 1, 1, 1, 1, 4, 4, 4 }
    };

    // Datos de los personajes
    static String[] nombres = {
        "Avery", "Bruno", "Christian",
        "Daphne", "Ethan", "Fabian", "Vicky"
    };

    static char[] letras = {
        'A', 'B', 'C', 'D', 'E', 'F', 'V'
    };

    // Indica qué personajes ya están colocados
    static boolean[] colocados = new boolean[7];

    static boolean win = false;

    // Colores
    static final String ROJO = "\u001B[41m";
    static final String AZUL = "\u001B[44m";
    static final String VERDE = "\u001B[42m";
    static final String AMARILLO = "\u001B[43m";
    static final String RESET = "\u001B[0m";

    static char[][] matrizX = new char[TAM][TAM];

    public static void main(String[] args) {

        // Inicializar tablero con puntos
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                tablero[i][j] = '.';
            }
        }

        tableroOg();
        menuAccion();
    }

    // Devuelve el símbolo correspondiente a un elemento
    public static char simboloElemento(int elemento) {

        switch (elemento) {

            case SILLA:
                return 'S';

            case ALFOMBRA:
                return '=';

            case ARBOL:
                return 'T';

            case FLORES:
                return '*';

            case PIEDRA:
                return 'P';

            case MESA:
                return 'M';

            default:
                return '.';
        }
    }

    // Comprueba si una casilla puede ser ocupada
    public static boolean esTransitable(int fila, int columna) {

        int elemento = elementos[fila][columna];

        return elemento == VACIO
                || elemento == SILLA
                || elemento == ALFOMBRA;
    }

    // Muestra el tablero original
    public static void tableroOg() {

        System.out.println("\nTABLERO ORIGINAL");

        for (int i = 0; i < TAM; i++) {

            System.out.print("| ");

            for (int j = 0; j < TAM; j++) {
                pintar(i, j);
            }

            System.out.print("|");
            System.out.println();
        }
    }

    // Pinta una casilla según su zona
    public static void pintar(int i, int j) {

        if (zonas[i][j] == PICNIC) {
            System.out.print(VERDE + simboloElemento(elementos[i][j])
                    + " " + RESET);
        } else if (zonas[i][j] == JARDIN) {
            System.out.print(AMARILLO + simboloElemento(elementos[i][j])
                    + " " + RESET);
        } else if (zonas[i][j] == ESTANQUE) {
            System.out.print(AZUL + simboloElemento(elementos[i][j])
                    + " " + RESET);
        } else if (zonas[i][j] == CENADOR) {
            System.out.print(ROJO + simboloElemento(elementos[i][j])
                    + " " + RESET);
        }
    }

    // Muestra las pistas de los personajes
    public static void mostrarPersonajes() {

        System.out.println("Avery: Estaba sobre una alfombra");
        System.out.println("Bruno: Estaba sentado en una silla en el cenador");
        System.out.println("Christian: Estaba en zona de picnic");
        System.out.println("Daphne: Estaba junto a unas flores y junto a un árbol");
        System.out.println("Ethan: Estaba sentado en una silla");
        System.out.println("Fabian: Estaba en el estanque al norte de Ethan");
        System.out.println("Vicky: Estaba sola con el asesino");
    }

    // Menú principal
    public static void menuAccion() {

        int choose;

        do {

            System.out.println("\n¿Qué deseas hacer?");
            System.out.println("------------------");
            System.out.println("1: Colocar un personaje");
            System.out.println("2: Retirar un personaje");
            System.out.println("3: Intentar ganar");
            System.out.println("4: Mostrar pistas");
            System.out.print("Opción: ");

            choose = teclado.nextInt();

            switch (choose) {

                case 1:
                    colocarPersonaje();
                    break;

                case 2:
                    retirarPersonaje();
                    break;

                case 3:

                    win = finalizarPartida();

                    if (!win) {
                        System.out.println("Todavía no has resuelto el misterio.");
                    }

                    break;

                case 4:
                    mostrarPersonajes();
                    break;

                default:
                    System.out.println("Opción no válida");
                    break;
            }

            tableroNew();

        } while (!win);

        System.out.println("\n¡ENHORABUENA! Has resuelto el Murdoku.");
    }

    // Colocar un personaje
    public static void colocarPersonaje() {

        char letra;
        int indice = -1;
        int fila;
        int col;

        System.out.println("Introduce la letra del personaje:");
        letra = teclado.next().toUpperCase().charAt(0);

        // Buscar personaje
        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == letra) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {

            System.out.println("La letra no existe");

        } else if (colocados[indice]) {

            System.out.println("El personaje ya está colocado");

        } else {

            System.out.println("Introduce las coordenadas (0-6)");

            System.out.print("Fila: ");
            fila = teclado.nextInt();

            System.out.print("Columna: ");
            col = teclado.nextInt();

            // Comprobar límites
            if (fila < 0 || fila >= TAM || col < 0 || col >= TAM) {

                System.out.println("Coordenadas fuera del tablero");

            } else if (tablero[fila][col] != '.') {

                System.out.println("La casilla ya está ocupada");

            } else if (!esTransitable(fila, col)) {

                System.out.println("La casilla no es transitable");

            } else if (matrizX[fila][col] == 'X') {

                System.out.println("No se puede colocar un personaje en una X");

            } else {

                // Colocar personaje
                tablero[fila][col] = letra;

                // Actualizar array de personajes colocados
                colocados[indice] = true;

                // Actualizar las X
                actualizarX();

                System.out.println("Personaje colocado correctamente");
            }
        }
    }

    // Comprueba si hay otro personaje en la misma fila o columna
    public static boolean colocadosAdyacentes(int fila, int col) {

        for (int j = 0; j < TAM; j++) {

            if (j != col && cordChar(fila, j)) {
                return true;
            }
        }

        for (int i = 0; i < TAM; i++) {

            if (i != fila && cordChar(i, col)) {
                return true;
            }
        }

        return false;
    }

    // Retirar un personaje
    public static void retirarPersonaje() {

        char letra;
        int indice = -1;

        System.out.println("Introduce la letra del personaje que deseas eliminar:");
        letra = teclado.next().toUpperCase().charAt(0);

        // Buscar personaje
        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == letra) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {

            System.out.println("La letra no existe");

        } else if (!colocados[indice]) {

            System.out.println("El personaje no está en el tablero");

        } else {

            // Recorrer tablero para eliminar personaje
            for (int i = 0; i < TAM; i++) {

                for (int j = 0; j < TAM; j++) {

                    if (tablero[i][j] == letra) {
                        tablero[i][j] = '.';
                    }
                }
            }

            colocados[indice] = false;

            // Recalcular X
            actualizarX();

            System.out.println("Personaje eliminado correctamente");
        }
    }

    // Mostrar el tablero actualizado
    public static void tableroNew() {

        actualizarX();

        System.out.println("\nTABLERO ACTUALIZADO");

        for (int i = 0; i < TAM; i++) {

            System.out.print("| ");

            for (int j = 0; j < TAM; j++) {

                if (cordChar(i, j)) {

                    pintarColor(i, j, tablero[i][j]);

                } else if (matrizX[i][j] == 'X') {

                    pintarColor(i, j, 'X');

                } else {

                    pintar(i, j);
                }
            }

            System.out.print("|");
            System.out.println();
        }
    }

    // Pinta cualquier símbolo con el color de su zona
    public static void pintarColor(int i, int j, char simbolo) {

        if (zonas[i][j] == PICNIC) {
            System.out.print(VERDE + simbolo + " " + RESET);
        } else if (zonas[i][j] == JARDIN) {
            System.out.print(AMARILLO + simbolo + " " + RESET);
        } else if (zonas[i][j] == ESTANQUE) {
            System.out.print(AZUL + simbolo + " " + RESET);
        } else if (zonas[i][j] == CENADOR) {
            System.out.print(ROJO + simbolo + " " + RESET);
        }
    }

    // Comprueba si una casilla contiene un personaje
    public static boolean cordChar(int i, int j) {

        for (int k = 0; k < letras.length; k++) {

            if (tablero[i][j] == letras[k]) {
                return true;
            }
        }

        return false;
    }

    // Marca las X de una fila y una columna
    public static void pintarX(int fila, int col, char[][] matrizX) {

        // Marcar fila
        for (int j = 0; j < TAM; j++) {

            if (tablero[fila][j] == '.'
                    && esTransitable(fila, j)) {

                matrizX[fila][j] = 'X';
            }
        }

        // Marcar columna
        for (int i = 0; i < TAM; i++) {

            if (tablero[i][col] == '.'
                    && esTransitable(i, col)) {

                matrizX[i][col] = 'X';
            }
        }
    }

    // Actualiza todas las X del tablero
    public static void actualizarX() {

        // Limpiar X anteriores
        matrizX = new char[TAM][TAM];

        // Recorrer tablero buscando personajes
        for (int i = 0; i < TAM; i++) {

            for (int j = 0; j < TAM; j++) {

                if (cordChar(i, j)) {
                    pintarX(i, j, matrizX);
                }
            }
        }
    }

    // Comprueba si un personaje está junto a un elemento
    public static boolean juntoElemento(int fila, int col, int elemento) {

        int[] desplazamientoFila = {-1, 1, 0, 0};
        int[] desplazamientoCol = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {

            int nuevaFila = fila + desplazamientoFila[i];
            int nuevaCol = col + desplazamientoCol[i];

            if (nuevaFila >= 0 && nuevaFila < TAM
                    && nuevaCol >= 0 && nuevaCol < TAM) {

                if (elementos[nuevaFila][nuevaCol] == elemento) {
                    return true;
                }
            }
        }

        return false;
    }

    // Buscar la posición de un personaje
    public static int[] buscarPersonaje(char letra) {

        for (int i = 0; i < TAM; i++) {

            for (int j = 0; j < TAM; j++) {

                if (tablero[i][j] == letra) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    // Comprobar si todos los personajes están colocados
    public static boolean comprobarColocados() {

        for (int i = 0; i < colocados.length; i++) {

            if (!colocados[i]) {
                return false;
            }
        }

        return true;
    }

    // Comprobar si se ha resuelto el Murdoku
    public static boolean finalizarPartida() {

        // Comprobar que todos estén colocados
        if (!comprobarColocados()) {

            System.out.println("Debes colocar a todos los personajes");
            return false;
        }

        int[] posicionA = buscarPersonaje('A');
        int[] posicionB = buscarPersonaje('B');
        int[] posicionC = buscarPersonaje('C');
        int[] posicionD = buscarPersonaje('D');
        int[] posicionE = buscarPersonaje('E');
        int[] posicionF = buscarPersonaje('F');
        int[] posicionV = buscarPersonaje('V');

        // COMPROBAR AVERY: SOBRE UNA ALFOMBRA
        if (elementos[posicionA[0]][posicionA[1]] != ALFOMBRA) {

            System.out.println("Avery debe estar sobre una alfombra");
            return false;
        }

        // COMPROBAR BRUNO: SILLA EN EL CENADOR
        if (elementos[posicionB[0]][posicionB[1]] != SILLA
                || zonas[posicionB[0]][posicionB[1]] != CENADOR) {

            System.out.println("Bruno debe estar en una silla del cenador");
            return false;
        }

        // COMPROBAR CHRISTIAN: ZONA DE PICNIC
        if (zonas[posicionC[0]][posicionC[1]] != PICNIC) {

            System.out.println("Christian debe estar en la zona de picnic");
            return false;
        }

        // COMPROBAR DAPHNE: JUNTO A FLORES Y ÁRBOL
        if (!juntoElemento(posicionD[0], posicionD[1], FLORES)
                || !juntoElemento(posicionD[0], posicionD[1], ARBOL)) {

            System.out.println("Daphne debe estar junto a unas flores y un árbol");
            return false;
        }

        // COMPROBAR ETHAN: SENTADO EN UNA SILLA
        if (elementos[posicionE[0]][posicionE[1]] != SILLA) {

            System.out.println("Ethan debe estar sentado en una silla");
            return false;
        }

        // COMPROBAR FABIAN: EN EL ESTANQUE Y AL NORTE DE ETHAN
        if (zonas[posicionF[0]][posicionF[1]] != ESTANQUE) {

            System.out.println("Fabian debe estar en el estanque");
            return false;
        }

        if (posicionF[0] >= posicionE[0]) {

            System.out.println("Fabian debe estar al norte de Ethan");
            return false;
        }

        // COMPROBAR VICKY: SOLA CON EL ASESINO
        int zonaVicky = zonas[posicionV[0]][posicionV[1]];

        int personasEnZona = 0;
        char asesino = ' ';

        for (int i = 0; i < TAM; i++) {

            for (int j = 0; j < TAM; j++) {

                if (zonas[i][j] == zonaVicky && cordChar(i, j)) {

                    personasEnZona++;

                    if (tablero[i][j] != 'V') {
                        asesino = tablero[i][j];
                    }
                }
            }
        }

        if (personasEnZona != 2) {

            System.out.println("Vicky debe estar sola con el asesino");
            return false;

        }

        // Buscar el nombre del asesino
        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == asesino) {

                System.out.println("\n¡MISTERIO RESUELTO!");
                System.out.println("El asesino es: " + nombres[i]);

                return true;
            }
        }

        return false;
    }
}
