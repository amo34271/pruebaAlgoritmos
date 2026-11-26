package AEstrella;

import java.util.Objects;

public class Nodo implements Comparable<Nodo> {
    public int fila;
    public int columna;
    public double g; // Coste real desde el inicio
    public double h; // Heurística estimada hasta el objetivo
    public double f; // Coste total: g + h
    public Nodo padre;

    public Nodo(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.g = Double.POSITIVE_INFINITY;
    }

    public void calcularF() {
        this.f = this.g + this.h;
    }

    @Override
    public int compareTo(Nodo otro) {
        return Double.compare(this.f, otro.f);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Nodo nodo)) return false;
        return fila == nodo.fila && columna == nodo.columna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fila, columna);
    }
}