import java.util.Scanner;

class Conecta4 {
    Scanner scanner = new Scanner(System.in);
    int[][] tablero = new int[6][7];
//    int[][] tablero = {
//            {0, 0, 0, 1, 0, 0, 0},
//            {0, 0, 1, 0, 0, 0, 0},
//            {0, 1, 0, 0, 0, 0, 0},
//            {1, 0, 0, 0, 0, 0, 0},
//            {0, 0, 0, 0, 0, 0, 0},
//            {0, 0, 0, 0, 0, 0, 0}
//    };
    
    int columna;
    int jugador = 1;
    boolean bingo;

    void mostrarTablero() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                if (tablero[i][j] == 0) {
                    System.out.print("⚪");
                } else if (tablero[i][j] == 1) {
                    System.out.print("🔴");
                } else {
                    System.out.print("🟡");
                }
            }
            System.out.println();
        }
    }

    void pedirColumna() {
        columna = scanner.nextInt();
    }


    void colocarFicha() {
        for (int i = 5; i >= 0; i--) {
            if (tablero[i][columna] == 0) {
                tablero[i][columna] = jugador;
                break;
            }
        }
    }

    void cambiarTurno() {
        if (jugador == 1) {
            jugador = 2;
        } else if (jugador == 2) {
            jugador = 1;
        }
    }

    void comprobarGanador(){
        // Horizontal -
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 4; j++) { // Solo busca hasta la columna 3 para que no se salga a la derecha
                if (tablero[i][j] != 0 &&
                        tablero[i][j] == tablero[i][j+1] &&
                        tablero[i][j] == tablero[i][j+2] &&
                        tablero[i][j] == tablero[i][j+3]) {
                    bingo = true;
                    return;
                }
            }
        }

        // Vertical |
        for (int i = 0; i < 3; i++) { // Solo busca hasta la fila 2 para que no se salga por abajo
            for (int j = 0; j < 7; j++) {
                if (tablero[i][j] != 0 &&
                        tablero[i][j] == tablero[i+1][j] &&
                        tablero[i][j] == tablero[i+2][j] &&
                        tablero[i][j] == tablero[i+3][j]) {
                    bingo = true;
                    return;
                }
            }
        }

        // Diagonal / (De abajo-izquierda a arriba-derecha)
        for (int i = 3; i < 6; i++) {
            for (int j = 0; j < 4; j++) {
                if (tablero[i][j] != 0 &&
                        tablero[i][j] == tablero[i-1][j+1] &&
                        tablero[i][j] == tablero[i-2][j+2] &&
                        tablero[i][j] == tablero[i-3][j+3]) {
                    bingo = true;
                    return;
                }
            }
        }

        // Diagonal \ (De arriba-izquierda a abajo-derecha)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (tablero[i][j] != 0 &&
                        tablero[i][j] == tablero[i+1][j+1] &&
                        tablero[i][j] == tablero[i+2][j+2] &&
                        tablero[i][j] == tablero[i+3][j+3]) {
                    bingo = true;
                    return;
                }
            }
        }
    }
//    void comprobarGanador(){
//        // Horizontal -
//        for (int i = 0; i < 6; i++) {
//            int contador = 1;
//            for (int j = 1; j < 7; j++) {
//                if (tablero[i][j] == tablero[i][j - 1] && tablero[i][j] != 0) {
//                    contador++;
//                } else {
//                    contador = 1;
//                }
//
//                if (contador == 4) {
//                    bingo = true;
//                    return;
//                }
//            }
//        }
//
//        // Vertical  |
//        for (int j = 0; j < 7; j++) {
//            int contador = 1;
//            for (int i = 5; i > 0; i--) {
//                if (tablero[i][j] == tablero[i - 1][j] && tablero[i][j] != 0) {
//                    contador++;
//                } else {
//                    contador = 1;
//                }
//
//                if (contador == 4) {
//                    bingo = true;
//                    return;
//                }
//
//            }
//        }
//
//        // FIX:
//        // Diagonal /
//        for (int i = 3; i < 9; i++) {
//            int contador = 1;
//
//            for (int j = Math.max(i - 4, 1); j <= i - Math.max(i - 6, 0); j++) {
//                if (tablero[i - j][j] == tablero[i - j + 1][j - 1] && tablero[i - j][j] != 0) {
//                    contador++;
//                } else {
//                    contador = 1;
//                }
//                if (contador == 4) {
//                    bingo = true;
//                    return;
//                }
//            }
//        }
//
//        // FIX:
//        // Diagonal \
//        for (int i = 3; i < 9; i++) {
//            int contador = 1;
//
//            for (int j = Math.max(7-i, 1); j <= i - Math.min(11-i, 6); j++) {
//                if (tablero[j-(6-i)][j] == tablero[j-(6-i)-1][j - 1] && tablero[j-(6-i)][j] != 0) {
//                    contador++;
//                } else {
//                    contador = 1;
//                }
//                if (contador == 4) {
//                    bingo = true;
//                    return;
//                }
//            }
//        }
//    }
}

public class Main {

    public static void main(String[] args) {

        Conecta4 conecta4 = new Conecta4();

        for (; ; ) {
            conecta4.mostrarTablero();
            conecta4.comprobarGanador();
            if (conecta4.bingo) {
                System.out.println("Ha ganado tal y cual");
                break;
            }
            conecta4.pedirColumna();
            conecta4.colocarFicha();
            conecta4.cambiarTurno();
        }
    }
}
