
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

    static final String ROJO = "\u001B[41m";
    static final String AZUL = "\u001B[44m";
    static final String VERDE = "\u001B[42m";
    static final String AMARILLO = "\u001B[43m";
    static final String RESET = "\u001B[0m";

    // Matriz donde se guardan las X
    static char[][] matrizX = new char[TAM][TAM];

    public static void main(String[] args) {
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

    public static void tableroOg() {

        for (int i = 0; i < elementos.length; i++) {

            System.out.print("| ");

            for (int j = 0; j < elementos[0].length; j++) {
                pintar(i, j);
            }

            System.out.print(" |");
            System.out.println();
        }
    }

    public static void pintar(int i, int j) {

        if (zonas[i][j] == 1) {
            System.out.print(VERDE + simboloElemento(elementos[i][j]) + " " + RESET);
        }

        if (zonas[i][j] == 2) {
            System.out.print(AMARILLO + simboloElemento(elementos[i][j]) + " " + RESET);
        }

        if (zonas[i][j] == 3) {
            System.out.print(AZUL + simboloElemento(elementos[i][j]) + " " + RESET);
        }

        if (zonas[i][j] == 4) {
            System.out.print(ROJO + simboloElemento(elementos[i][j]) + " " + RESET);
        }
    }

    public static void mostrarPersonajes() {

        System.out.println("Avery: Estaba sobre una alfombra");
        System.out.println("Bruno: Estaba sentado en una silla en el cenador");
        System.out.println("Christian: Estaba en zona de picnic");
        System.out.println("Daphne: Estaba junto a unas flores y junto a un árbol");
        System.out.println("Ethan: Estaba sentado en una silla");
        System.out.println("Fabian: Estaba en el estanque al norte de Ethan");
        System.out.println("Vicky: Estaba sola con el asesino");
    }

    public static void menuAccion() {

        do {

            System.out.println("¿Que deseas hacer?");
            System.out.println("------------------");
            System.out.println("1: Colocar un Personaje");
            System.out.println("2: Retirar un Personaje");
            System.out.println("3: intentar Ganar");

            int choose = teclado.nextInt();

            switch (choose) {

                case 1:
                    colocarPersonaje();
                    break;

                case 2:
                    retirarPersonaje();
                    break;

                case 3:
                    win = finalizarPartida();
                    break;

                default:
                    System.out.println("Opcion no válida");
                    break;
            }

            tableroNew();

        } while (!win);
    }

    // COLOCAR PERSONAJE
    public static void colocarPersonaje() {

        char letra;
        int indice = -1;
        int fila;
        int col;

        System.out.println("Introduce letra de personaje a colocar: ");
        letra = teclado.next().toUpperCase().charAt(0);

        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == letra) {
                indice = i;
            }
        }

        if (indice == -1) {

            System.out.println("La letra no existe");

        } else if (colocados[indice]) {

            System.out.println("El personaje introducido ya esta colocado");

        } else {

            System.out.println("Inserta las coordenadas donde lo quieres colocar");

            System.out.print("Fila: ");
            fila = teclado.nextInt();

            System.out.print("Columna: ");
            col = teclado.nextInt();

            // Comprobar que las coordenadas están dentro del tablero
            if (fila < 0 || fila >= TAM || col < 0 || col >= TAM) {

                System.out.println("Las coordenadas no son validas");

            } else {

                // Actualizar las X antes de comprobar la casilla
                actualizarX();

                if (cordChar(fila, col)) {

                    System.out.println("Ya hay un personaje en esa casilla");

                } else if (matrizX[fila][col] == 'X') {

                    System.out.println("No se puede colocar un personaje en una X");

                } else if (!esTransitable(fila, col)) {

                    System.out.println("No se puede colocar un personaje en una casilla no transitable");

                } else {

                    // Colocar el personaje
                    tablero[fila][col] = letra;

                    // Marcar el personaje como colocado
                    colocados[indice] = true;

                    // Actualizar las X del tablero
                    actualizarX();

                    System.out.println("Personaje colocado correctamente");
                }
            }
        }
    }

    // COMPROBAR SI UNA CASILLA TIENE UN PERSONAJE
    public static boolean cordChar(int i, int j) {

        for (int j2 = 0; j2 < letras.length; j2++) {

            if (tablero[i][j] == letras[j2]) {
                return true;
            }
        }

        return false;
    }

    // COMPROBAR SI UN CARACTER ES UN PERSONAJE
    public static boolean esPersonaje(char letra) {

        for (int i = 0; i < letras.length; i++) {

            if (letra == letras[i]) {
                return true;
            }
        }

        return false;
    }

    // RETIRAR PERSONAJE
    public static void retirarPersonaje() {

        char letra;
        int indice = -1;

        System.out.println("Introduce letra de personaje a eliminar: ");
        letra = teclado.next().toUpperCase().charAt(0);

        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == letra) {
                indice = i;
            }
        }

        if (indice == -1) {

            System.out.println("La letra no existe");

        } else if (!colocados[indice]) {

            System.out.println("El personaje no esta en el tablero");

        } else {

            // Buscar y eliminar el personaje
            for (int i = 0; i < TAM; i++) {

                for (int j = 0; j < TAM; j++) {

                    if (tablero[i][j] == letra) {
                        tablero[i][j] = '\0';
                    }
                }
            }

            colocados[indice] = false;

            // Volver a calcular las X
            actualizarX();

            System.out.println("Personaje eliminado");
        }
    }

    // ACTUALIZAR TODAS LAS X
    public static void actualizarX() {

        // Limpiar la matriz de X anteriores
        matrizX = new char[TAM][TAM];

        // Recorrer el tablero buscando personajes
        for (int i = 0; i < TAM; i++) {

            for (int j = 0; j < TAM; j++) {

                if (cordChar(i, j)) {

                    // Pintar las X de su fila y columna
                    pintarX(i, j, matrizX);
                }
            }
        }
    }

    // PINTAR LAS X DE UNA FILA Y UNA COLUMNA
    public static void pintarX(int fila, int col, char[][] matrizX) {

        // Marcar toda la fila
        for (int j = 0; j < TAM; j++) {

            if (!cordChar(fila, j)) {
                matrizX[fila][j] = 'X';
            }
        }

        // Marcar toda la columna
        for (int i = 0; i < TAM; i++) {

            if (!cordChar(i, col)) {
                matrizX[i][col] = 'X';
            }
        }
    }

    // MOSTRAR EL TABLERO ACTUALIZADO
    public static void tableroNew() {

        // Actualizar las X antes de mostrar el tablero
        actualizarX();

        for (int i = 0; i < elementos.length; i++) {

            System.out.print("| ");

            for (int j = 0; j < elementos[0].length; j++) {

                // Si hay un personaje, mostrarlo
                if (cordChar(i, j)) {

                    pintarZona(i, j, tablero[i][j]);

                // Si hay una X, mostrarla
                } else if (matrizX[i][j] == 'X') {

                    pintarZona(i, j, 'X');

                // Si no hay personaje ni X, mostrar el elemento original
                } else {

                    pintar(i, j);
                }
            }

            System.out.print(" |");
            System.out.println();
        }
    }

    // PINTAR UN CARACTER SEGUN EL COLOR DE SU ZONA
    public static void pintarZona(int i, int j, char caracter) {

        if (zonas[i][j] == 1) {
            System.out.print(VERDE + caracter + " " + RESET);
        }

        if (zonas[i][j] == 2) {
            System.out.print(AMARILLO + caracter + " " + RESET);
        }

        if (zonas[i][j] == 3) {
            System.out.print(AZUL + caracter + " " + RESET);
        }

        if (zonas[i][j] == 4) {
            System.out.print(ROJO + caracter + " " + RESET);
        }
    }

    // COMPROBAR SI ESTAN TODOS LOS PERSONAJES COLOCADOS
    public static boolean comprobarColocados() {

        boolean resultadoColocados = true;

        for (int i = 0; i < colocados.length; i++) {

            if (!colocados[i]) {
                resultadoColocados = false;
            }
        }

        return resultadoColocados;
    }

    // COMPROBAR SI SE HA GANADO
    public static boolean finalizarPartida() {

        boolean estanColocados = comprobarColocados();
        boolean finalizado = false;

        int filaEthan = -1;
        int filaFabian = -1;
        int filaVicky = -1;
        int colVicky = -1;

        int personasEnZona = 0;
        char asesino = ' ';
        int indice = -1;

        if (!estanColocados) {

            System.out.println("No estan todos los personajes colocados");

        } else {

            for (int i = 0; i < TAM; i++) {

                for (int j = 0; j < TAM; j++) {

                    if (tablero[i][j] == 'E') {
                        filaEthan = i;
                    }

                    if (tablero[i][j] == 'F') {
                        filaFabian = i;
                    }

                    if (tablero[i][j] == 'V') {
                        filaVicky = i;
                        colVicky = j;
                    }
                }
            }

            // Comprobar si Fabian esta al norte de Ethan
            if (filaFabian >= filaEthan) {

                System.out.println("Fabian no esta al norte de Ethan");

            } else {

                int zonaVicky = zonas[filaVicky][colVicky];

                // Contar personajes que estan en la zona de Vicky
                for (int i = 0; i < TAM; i++) {

                    for (int j = 0; j < TAM; j++) {

                        if (zonas[i][j] == zonaVicky && esPersonaje(tablero[i][j])) {

                            personasEnZona++;

                            if (tablero[i][j] != 'V') {
                                asesino = tablero[i][j];
                            }
                        }
                    }
                }

                if (personasEnZona != 2) {

                    System.out.println("Vicky debe estar sola con el asesino");

                } else {

                    for (int i = 0; i < letras.length; i++) {

                        if (letras[i] == asesino) {
                            indice = i;
                        }
                    }

                    if (indice != -1) {
                        System.out.println("El asesino es: " + nombres[indice]);
                        finalizado = true;
                    }
                }
            }
        }

        return finalizado;
    }
}
