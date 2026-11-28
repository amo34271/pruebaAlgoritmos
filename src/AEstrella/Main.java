package AEstrella;

import java.util.*;

public class Main {

    private static final int[][] DIRECCIONES = {
            {-1, 0}, // Arriba
            {1, 0},  // Abajo
            {0, -1}, // Izquierda
            {0, 1}   // Derecha
    };

    // Distancia Manhattan: admisible para movimiento en 4 direcciones
    private static double heuristicaManhattan(int filaActual, int colActual, int filaMeta, int colMeta) {
        return Math.abs(filaActual - filaMeta) + Math.abs(colActual - colMeta);
    }

    public static List<Nodo> buscarCamino(int[][] mapa, int[] inicioCoords, int[] metaCoords) {
        int filas = mapa.length;
        int columnas = mapa[0].length;

        Nodo[][] nodos = new Nodo[filas][columnas];
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                nodos[r][c] = new Nodo(r, c);
            }
        }

        Nodo inicio = nodos[inicioCoords[0]][inicioCoords[1]];
        Nodo meta = nodos[metaCoords[0]][metaCoords[1]];

        inicio.g = 0;
        inicio.h = heuristicaManhattan(inicio.fila, inicio.columna, meta.fila, meta.columna);
        inicio.calcularF();

        PriorityQueue<Nodo> listaAbierta = new PriorityQueue<>();
        Set<Nodo> listaCerrada = new HashSet<>();

        listaAbierta.add(inicio);

        while (!listaAbierta.isEmpty()) {
            Nodo actual = listaAbierta.poll(); // Extrae el nodo con menor f(n)

            if (actual.equals(meta)) {
                return reconstruirCamino(actual);
            }

            listaCerrada.add(actual);

            for (int[] dir : DIRECCIONES) {
                int nuevaFila = actual.fila + dir[0];
                int nuevaCol = actual.columna + dir[1];

                // Comprobar límites del mapa
                if (nuevaFila < 0 || nuevaFila >= filas || nuevaCol < 0 || nuevaCol >= columnas) {
                    continue;
                }

                // Ignorar obstáculos (1) o nodos ya cerrados
                if (mapa[nuevaFila][nuevaCol] == 1) {
                    continue;
                }
                // Casilla auxiliar (auxiliar por nueva fila y columna) que compruebo si ya he pasado antes
                Nodo vecino = nodos[nuevaFila][nuevaCol];
                if (listaCerrada.contains(vecino)) {
                    continue;
                }

                double tentativaG = actual.g + 1.0;

                if (tentativaG < vecino.g) {
                    vecino.padre = actual;
                    vecino.g = tentativaG;
                    vecino.h = heuristicaManhattan(nuevaFila, nuevaCol, meta.fila, meta.columna);
                    vecino.calcularF();

                    // Reordenar en la cola si ya estaba presente
                    if (listaAbierta.contains(vecino)) {
                        listaAbierta.remove(vecino);
                    }
                    listaAbierta.add(vecino);
                }
            }
        }

        return Collections.emptyList(); // No hay camino posible
    }

    private static List<Nodo> reconstruirCamino(Nodo meta) {
        List<Nodo> camino = new ArrayList<>();
        Nodo actual = meta;
        while (actual != null) {
            camino.add(actual);
            actual = actual.padre;
        }
        Collections.reverse(camino);
        return camino;
    }

    public static void main(String[] args) {
        // 0 = libre, 1 = muro/obstáculo
        int[][] mapa = {
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 1, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0}
        };

        int[] inicio = {0, 0};
        int[] meta = {4, 4};

        List<Nodo> camino = buscarCamino(mapa, inicio, meta);

        if (camino.isEmpty()) {
            System.out.println("No se encontró un camino.");
        } else {
            System.out.println("Longitud del camino (pasos): " + (camino.size() - 1));
            imprimirMapaConCamino(mapa, camino, inicio, meta);
        }
    }

    private static void imprimirMapaConCamino(int[][] mapa, List<Nodo> camino, int[] inicio, int[] meta) {
        char[][] visual = new char[mapa.length][mapa[0].length];
        for (int r = 0; r < mapa.length; r++) {
            for (int c = 0; c < mapa[0].length; c++) {
                visual[r][c] = (mapa[r][c] == 1) ? '#' : '.';
            }
        }

        for (Nodo n : camino) {
            visual[n.fila][n.columna] = '*';
        }
        visual[inicio[0]][inicio[1]] = 'S';
        visual[meta[0]][meta[1]] = 'E';

        for (char[] fila : visual) {
            for (char celda : fila) {
                System.out.print(celda + " ");
            }
            System.out.println();
        }
    }
}