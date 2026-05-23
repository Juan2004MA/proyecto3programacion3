package com.mycompany.proyecto3programacion3;

/**
 * Nodo de la lista ortogonal (matriz dispersa).
 * <p>
 * Puede ser el nodo raíz, una cabecera de fila/columna o un nodo de datos con vehículo.
 * Cada nodo mantiene cuatro enlaces: arriba, abajo, izquierda y derecha.
 */
public class Nodo {

    /** Índice de fila; -1 en cabeceras de columna y en la raíz. */
    private int fila;

    /** Índice de columna; -1 en cabeceras de fila y en la raíz. */
    private int columna;

    private Vehiculo vehiculo;

    private Nodo arriba;
    private Nodo abajo;
    private Nodo izquierda;
    private Nodo derecha;

    public Nodo(int fila, int columna, Vehiculo vehiculo) {
        this.fila = fila;
        this.columna = columna;
        this.vehiculo = vehiculo;
    }

    public static Nodo crearRaiz() {
        return new Nodo(-1, -1, null);
    }

    public static Nodo crearCabeceraFila(int fila) {
        return new Nodo(fila, -1, null);
    }

    public static Nodo crearCabeceraColumna(int columna) {
        return new Nodo(-1, columna, null);
    }

    public static Nodo crearDato(int fila, int columna, Vehiculo vehiculo) {
        return new Nodo(fila, columna, vehiculo);
    }

    public boolean esRaiz() {
        return fila == -1 && columna == -1 && vehiculo == null;
    }

    public boolean esCabeceraFila() {
        return fila >= 0 && columna == -1 && vehiculo == null;
    }

    public boolean esCabeceraColumna() {
        return columna >= 0 && fila == -1 && vehiculo == null;
    }

    public boolean esDato() {
        return vehiculo != null;
    }

    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Nodo getArriba() {
        return arriba;
    }

    public void setArriba(Nodo arriba) {
        this.arriba = arriba;
    }

    public Nodo getAbajo() {
        return abajo;
    }

    public void setAbajo(Nodo abajo) {
        this.abajo = abajo;
    }

    public Nodo getIzquierda() {
        return izquierda;
    }

    public void setIzquierda(Nodo izquierda) {
        this.izquierda = izquierda;
    }

    public Nodo getDerecha() {
        return derecha;
    }

    public void setDerecha(Nodo derecha) {
        this.derecha = derecha;
    }

    @Override
    public String toString() {
        if (esRaiz()) {
            return "Raiz";
        }
        if (esCabeceraFila()) {
            return "CabeceraFila[" + fila + "]";
        }
        if (esCabeceraColumna()) {
            return "CabeceraColumna[" + columna + "]";
        }
        return "(" + fila + "," + columna + ") " + vehiculo;
    }
}
