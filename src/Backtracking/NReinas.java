package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class NReinas {

    public static List<List<String>> resolverNReinas(int n) {
        List<List<String>> soluciones = new ArrayList<>();
        char[][] tablero = new char[n][n];

        // Inicializamos el tablero vacío con '.'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tablero[i][j] = '.';
            }
        }

        backtrack(0, tablero, soluciones);
        return soluciones;
    }

    private static void backtrack(int col, char[][] tablero, List<List<String>> soluciones) {
        int n = tablero.length;

        // Caso base: colocamos reinas en todas las columnas (0 a n-1)
        if (col == n) {
            soluciones.add(formatearTablero(tablero));
            return;
        }

        for (int fila = 0; fila < n; fila++) {
            if (esSeguro(tablero, fila, col)) {
                // 1. Elegir: colocamos la reina
                tablero[fila][col] = 'Q';

                // 2. Explorar: avanzamos a la siguiente columna
                backtrack(col + 1, tablero, soluciones);

                // 3. Retroceder (backtrack): quitamos la reina para probar otra fila
                tablero[fila][col] = '.';
            }
        }
    }

    private static boolean esSeguro(char[][] tablero, int fila, int col) {
        int n = tablero.length;

        // Revisar misma fila hacia la izquierda
        for (int c = 0; c < col; c++) {
            if (tablero[fila][c] == 'Q') {
                return false;
            }
        }

        // Revisar diagonal superior izquierda
        for (int f = fila - 1, c = col - 1; f >= 0 && c >= 0; f--, c--) {
            if (tablero[f][c] == 'Q') {
                return false;
            }
        }

        // Revisar diagonal inferior izquierda
        for (int f = fila + 1, c = col - 1; f < n && c >= 0; f++, c--) {
            if (tablero[f][c] == 'Q') {
                return false;
            }
        }

        return true;
    }

    private static List<String> formatearTablero(char[][] tablero) {
        List<String> resultado = new ArrayList<>();
        for (char[] fila : tablero) {
            resultado.add(new String(fila));
        }
        return resultado;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> soluciones = resolverNReinas(n);

        System.out.println("Total de soluciones para N = " + n + ": " + soluciones.size());
        for (int i = 0; i < soluciones.size(); i++) {
            System.out.println("\nSolución " + (i + 1) + ":");
            for (String fila : soluciones.get(i)) {
                System.out.println(fila);
            }
        }
    }
}
