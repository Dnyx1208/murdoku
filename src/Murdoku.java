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

                    break;
                default:
                    System.out.println("Opcion no válida");
                    break;
            }
            tableroNew();
        } while (win);
    }

    public static void colocarPersonaje() {
        char letra;
        int indice = -1; // índice centinela
        int fila = -1;
        int col = -1;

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
            System.out.println();
            System.out.print("Columna: ");
            col = teclado.nextInt();

            if (tablero[fila][col] == 'X') {
                System.out.println("No se puede colocar un personaje en una X");
            } else {
                if (!esTransitable(fila, col)) {
                    System.out.println("No se puede colocar un personaje en una casilla no transitable");
                } else {
                    for (int i = 0; i < tablero.length; i++) {
                        for (int j = 0; j < tablero.length; j++) {
                            tablero[fila][col] = letra;
                        }
                    }
                }
            }
        }
    }

    public static boolean colocadosAdyacentes(int fila, int col) {
        boolean check = false;
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[fila][j] == letras[i] || tablero[i][col] == letras[i]) {
                    check = true;
                }
            }
        }
        return check;
    }

    public static void retirarPersonaje() {

        char letra;
        int indice = -1; // índice centinela

        System.out.println("Introduce letra de personaje a eliminar: ");
        letra = teclado.next().toUpperCase().charAt(0);

        for (int i = 0; i < letras.length; i++) {

            if (letras[i] == letra) { // si la letra introducida se encuentra en el array
                indice = i; // se guarda la posicion i en índice
            }
        }

        if (indice == -1) { // si tras recorrer el array el índice sigue valiendo -1
            // significa que nunca entró en el if anterior por lo que la letra no existe
            System.out.println("La letra no existe");
        } else if (!colocados[indice]) { // si el índice vale de 0 a 6 pero esa posición da false en el array de
                                         // colocados , el personaje no está en el tablero
            System.out.println("El personaje no esta en el tablero");
        } else { // si se ha encontrado la letra o el personaje en el tablero ,se recorre el
                 // mismo para quitar el personaje
            for (int i = 0; i < TAM; i++) {
                for (int j = 0; j < TAM; j++) {

                    if (tablero[i][j] == letra) { // si dentro de las filas y columnas del tablero está la letra

                        tablero[i][j] = '.';// se sustituye la letra por un punto
                    }
                }
            }

            colocados[indice] = false; // al finalizar el bucle se convierte a false indicando que el personaje ha sido
                                       // eliminado
            System.out.println("Personaje eliminado");

        }
    }

    public static void tableroNew() {
        int ejeX = -1;
        int ejeY = -1;
        for (int i = 0; i < elementos.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < elementos[0].length; j++) {
                if (cordChar(ejeX, ejeY, i, j)) {
                    ejeY = i;
                    ejeX = j;
                    if (zonas[i][j] == 1) {
                        System.out.print(VERDE + tablero[i][j] + " " + RESET);
                    }
                    if (zonas[i][j] == 2) {
                        System.out.print(AMARILLO + tablero[i][j] + " " + RESET);
                    }
                    if (zonas[i][j] == 3) {
                        System.out.print(AZUL + tablero[i][j] + " " + RESET);
                    }
                    if (zonas[i][j] == 4) {
                        System.out.print(ROJO + tablero[i][j] + " " + RESET);
                    }
                } else if (i == ejeY || j == ejeX && !esTransitable(i, j)) {
                    if (zonas[i][j] == 1) {
                        System.out.print(VERDE + 'X' + " " + RESET);
                    }
                    if (zonas[i][j] == 2) {
                        System.out.print(AMARILLO + 'X' + " " + RESET);
                    }
                    if (zonas[i][j] == 3) {
                        System.out.print(AZUL + 'X' + " " + RESET);
                    }
                    if (zonas[i][j] == 4) {
                        System.out.print(ROJO + 'X' + " " + RESET);
                    }
                } else {
                    pintar(i, j);
                }

            }
            System.out.print(" |");
            System.out.println();
        }
    }

    public static boolean cordChar(int ejeX, int ejeY, int i, int j) {
        for (int j2 = 0; j2 < letras.length; j2++) {
            if (tablero[i][j] == letras[j2]) {
                return true;
            }
        }
        return false;
    }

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


        if (!estanColocados) { // al no haber personajes se imprime un mensaje indicándolo
            System.out.println("No hay personajes");

        } else { // si hay personajes en el tablero el valor de los tres se guardan en sus filas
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

            if (filaFabian >= filaEthan) { // se comprueba si fabián está al norte de ethan

                System.out.println("Fabian no esta al norte de Ethan");
            } else {// si no se obtiene la zona de vicky
                int zonaVicky = zonas[filaVicky][colVicky];

                for (int i = 0; i < TAM; i++) {
                    for (int j = 0; j < TAM; j++) {
                        // si la casilla es zona de vicky y está ocupada se incrementa el contador
                        if (zonas[i][j] == zonaVicky && tablero[i][j] != ' ') {

                            personasEnZona++;

                            if (tablero[i][j] != 'V') { // si en la casilla no está vicky es el sospechoso
                                asesino = tablero[i][j];
                            }
                        }
                    }
                }

                if (personasEnZona != 2) { // si solo hay dos personas en la casilla se imprime el mensaje
                    System.out.println("Vicky debe estar sola con el asesino");
                } else {// se obtiene el nombre del asesino buscando su posición en el array de letras
                    for (int i = 0; i < letras.length; i++) {
                        if (letras[i] == asesino) {
                            indice = i;
                        }
                    }

                    System.out.println("El asesino es : " + nombres[indice]);
                    finalizado = true; // la partida finaliza
                }
            }

        }

        return finalizado;
    }

    public static boolean comprobarColocados() {

        boolean resultadoColocados = true;

        for (int i = 0; i < colocados.length; i++) {

            if (!colocados[i]) {// si no hay ningún personaje colocado en cualquier posición del array

                resultadoColocados = false; // la variable pasa a valer false
            }

        }

        return resultadoColocados;

    }

    public static boolean comprobarPista(char letra, int fila, int col) {

        switch (letra) {

            case 'A':
                if (elementos[fila][col] != ALFOMBRA) {
                    System.out.println("incorrecto: Avery tiene que estar en la alfombra");
                    return false;
                }
                return true;
            case 'B':
                if (elementos[fila][col] != SILLA && zonas[fila][col] != CENADOR) {
                    System.out.println("incorrecto: Bruno tiene que estar en la silla dentro de el cenador ");
                    return false;
                }
                return true;
            case 'C':
                if (zonas[fila][col] != PICNIC) {
                    System.out.println("incorrecto: Christian tiene que estar en el picnic");
                    return false;
                }
                return true;

            case 'D':
                if(!comprobarPistaDaphne(fila, col)){
                    System.out.println("incorrecto: Daphne tiene que estar junto a las flores y un arbol");
                    return false;
                }
                return true;

            case 'E':
                if (elementos[fila][col] != SILLA) {
                    System.out.println("incorrecto: Ethan tiene que estar sentado en una silla");
                    return false;
                }
                return true;

            case 'F':
                if (zonas[fila][col] != ESTANQUE) {
                    System.out.println("incorrecto: Fabian tiene que estar en el Estanque.");
                    return false;
                }
                return true;
            case 'V':
                return true;
            default:
                return false;
            }
        }

        /**
         * Se comprueban lasc cuatro casillas fila -1 +1 columna -1 + 1 que esté en la misma zona y comprueba si es flores o arbol
         * @param fila
         * @param col
         * @return
         */
        public static boolean comprobarPistaDaphne(int fila, int col){

            boolean tieneFlores=false;
            boolean tieneArbol=false;
            int zonaDaphne=zonas[fila][col];
 
            //Casilla de arriba
            if(fila-1>=0 && zonas[fila-1][col]==zonaDaphne){
                if(elementos[fila-1][col]==FLORES) tieneFlores=true;
                if(elementos[fila-1][col]==ARBOL) tieneArbol=true;
            
            }
            //casilla de abajo
            if(fila+1<TAM && zonas[fila+1][col]==zonaDaphne){
                if(elementos[fila+1][col]==FLORES) tieneFlores=true;
                if(elementos[fila+1][col]==ARBOL) tieneArbol=true;
            }
            //casilla izquierda
            if(col-1>=0 && zonas[fila][col-1]==zonaDaphne){
                if(elementos[fila][col-1]==FLORES) tieneFlores=true;
                if(elementos[fila][col-1]==ARBOL) tieneArbol=true;
            }
            //casilla derecha
            if(col+1<TAM && zonas[fila][col+1]==zonaDaphne){
                if(elementos[fila][col+1]==FLORES) tieneFlores=true;
                if(elementos[fila][col+1]==ARBOL) tieneArbol=true;
            }
        

         return tieneFlores && tieneArbol;
    }

}