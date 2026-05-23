package com.mycompany.proyecto3programacion3;

import java.util.ArrayList;
import java.util.List;

/**
 * Matriz ortogonal (lista ortogonal) para almacenar vehículos en posiciones dispersas.
 * <p>
 * La raíz enlaza horizontalmente las cabeceras de columna y verticalmente las cabeceras de fila.
 * Cada nodo de datos participa en dos listas: la de su fila (izquierda/derecha) y la de su columna (arriba/abajo).
 */
public class MatrizOrtogonal {

    private final Nodo raiz;

    public MatrizOrtogonal() {
        this.raiz = Nodo.crearRaiz();
    }

    public Nodo getRaiz() {
        return raiz;
    }

    /**
     * Inserta un vehículo en la posición (fila, columna).
     *
     * @return {@code true} si se insertó; {@code false} si la celda ya estaba ocupada o los índices son inválidos
     */
    public boolean insertar(int fila, int columna, Vehiculo vehiculo) {
        if (fila < 0 || columna < 0 || vehiculo == null) {
            return false;
        }
        if (buscarPorPosicion(fila, columna) != null) {
            return false;
        }

        Nodo cabeceraFila = obtenerOCrearCabeceraFila(fila);
        Nodo cabeceraColumna = obtenerOCrearCabeceraColumna(columna);
        Nodo nuevo = Nodo.crearDato(fila, columna, vehiculo);

        insertarEnFila(cabeceraFila, nuevo);
        insertarEnColumna(cabeceraColumna, nuevo);
        return true;
    }

    /**
     * Busca un vehículo por posición exacta.
     */
    public Vehiculo buscarPorPosicion(int fila, int columna) {
        Nodo cabeceraFila = buscarCabeceraFila(fila);
        if (cabeceraFila == null) {
            return null;
        }
        Nodo actual = cabeceraFila.getDerecha();
        while (actual != null && actual.esDato()) {
            if (actual.getColumna() == columna) {
                return actual.getVehiculo();
            }
            if (actual.getColumna() > columna) {
                break;
            }
            actual = actual.getDerecha();
        }
        return null;
    }

    /**
     * Busca todos los vehículos que cumplan los criterios indicados (uno o varios campos).
     */
    public List<ResultadoBusqueda> buscar(CriterioBusqueda criterio) {
        List<ResultadoBusqueda> resultados = new ArrayList<>();
        if (criterio == null || !criterio.tieneAlgunCriterio()) {
            return resultados;
        }

        Nodo cabeceraFila = raiz.getAbajo();
        while (cabeceraFila != null) {
            Nodo dato = cabeceraFila.getDerecha();
            while (dato != null && dato.esDato()) {
                if (criterio.coincide(dato.getVehiculo())) {
                    resultados.add(new ResultadoBusqueda(dato.getFila(), dato.getColumna(), dato.getVehiculo()));
                }
                dato = dato.getDerecha();
            }
            cabeceraFila = cabeceraFila.getAbajo();
        }
        return resultados;
    }

    /**
     * Elimina el vehículo en (fila, columna) y repara los cuatro enlaces.
     */
    public boolean eliminar(int fila, int columna) {
        Nodo cabeceraFila = buscarCabeceraFila(fila);
        if (cabeceraFila == null) {
            return false;
        }

        Nodo objetivo = cabeceraFila.getDerecha();
        while (objetivo != null && objetivo.esDato()) {
            if (objetivo.getColumna() == columna) {
                desenlazarNodo(objetivo);
                eliminarCabeceraSiVacia(cabeceraFila);
                Nodo cabeceraColumna = buscarCabeceraColumna(columna);
                if (cabeceraColumna != null) {
                    eliminarCabeceraSiVacia(cabeceraColumna);
                }
                return true;
            }
            if (objetivo.getColumna() > columna) {
                break;
            }
            objetivo = objetivo.getDerecha();
        }
        return false;
    }

    public int contarVehiculos() {
        int total = 0;
        Nodo cabeceraFila = raiz.getAbajo();
        while (cabeceraFila != null) {
            Nodo dato = cabeceraFila.getDerecha();
            while (dato != null && dato.esDato()) {
                total++;
                dato = dato.getDerecha();
            }
            cabeceraFila = cabeceraFila.getAbajo();
        }
        return total;
    }

    public String imprimirEstructura() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Matriz ortogonal (").append(contarVehiculos()).append(" vehículo(s)) ===\n");

        Nodo cabeceraColumna = raiz.getDerecha();
        if (cabeceraColumna == null) {
            sb.append("(vacía)\n");
            return sb.toString();
        }

        sb.append("Cabeceras de columna: ");
        while (cabeceraColumna != null) {
            sb.append(cabeceraColumna.getColumna()).append(" ");
            cabeceraColumna = cabeceraColumna.getDerecha();
        }
        sb.append("\n");

        Nodo cabeceraFila = raiz.getAbajo();
        while (cabeceraFila != null) {
            sb.append("Fila ").append(cabeceraFila.getFila()).append(": ");
            Nodo dato = cabeceraFila.getDerecha();
            if (dato == null) {
                sb.append("(sin datos)");
            }
            while (dato != null && dato.esDato()) {
                sb.append("[").append(dato.getColumna()).append("] ")
                        .append(dato.getVehiculo().getPlaca()).append(" ");
                dato = dato.getDerecha();
            }
            sb.append("\n");
            cabeceraFila = cabeceraFila.getAbajo();
        }
        return sb.toString();
    }

    private Nodo buscarCabeceraFila(int fila) {
        Nodo actual = raiz.getAbajo();
        while (actual != null) {
            if (actual.getFila() == fila) {
                return actual;
            }
            if (actual.getFila() > fila) {
                break;
            }
            actual = actual.getAbajo();
        }
        return null;
    }

    private Nodo buscarCabeceraColumna(int columna) {
        Nodo actual = raiz.getDerecha();
        while (actual != null) {
            if (actual.getColumna() == columna) {
                return actual;
            }
            if (actual.getColumna() > columna) {
                break;
            }
            actual = actual.getDerecha();
        }
        return null;
    }

    private Nodo obtenerOCrearCabeceraFila(int fila) {
        Nodo anterior = raiz;
        Nodo actual = raiz.getAbajo();

        while (actual != null && actual.getFila() < fila) {
            anterior = actual;
            actual = actual.getAbajo();
        }

        if (actual != null && actual.getFila() == fila) {
            return actual;
        }

        Nodo nueva = Nodo.crearCabeceraFila(fila);
        nueva.setArriba(anterior);
        nueva.setAbajo(actual);
        if (anterior != raiz) {
            anterior.setAbajo(nueva);
        } else {
            raiz.setAbajo(nueva);
        }
        if (actual != null) {
            actual.setArriba(nueva);
        }
        return nueva;
    }

    private Nodo obtenerOCrearCabeceraColumna(int columna) {
        Nodo anterior = raiz;
        Nodo actual = raiz.getDerecha();

        while (actual != null && actual.getColumna() < columna) {
            anterior = actual;
            actual = actual.getDerecha();
        }

        if (actual != null && actual.getColumna() == columna) {
            return actual;
        }

        Nodo nueva = Nodo.crearCabeceraColumna(columna);
        nueva.setIzquierda(anterior);
        nueva.setDerecha(actual);
        if (anterior != raiz) {
            anterior.setDerecha(nueva);
        } else {
            raiz.setDerecha(nueva);
        }
        if (actual != null) {
            actual.setIzquierda(nueva);
        }
        return nueva;
    }

    private void insertarEnFila(Nodo cabeceraFila, Nodo nuevo) {
        Nodo anterior = cabeceraFila;
        Nodo actual = cabeceraFila.getDerecha();

        while (actual != null && actual.esDato() && actual.getColumna() < nuevo.getColumna()) {
            anterior = actual;
            actual = actual.getDerecha();
        }

        nuevo.setIzquierda(anterior);
        nuevo.setDerecha(actual);
        anterior.setDerecha(nuevo);
        if (actual != null) {
            actual.setIzquierda(nuevo);
        }
    }

    private void insertarEnColumna(Nodo cabeceraColumna, Nodo nuevo) {
        Nodo anterior = cabeceraColumna;
        Nodo actual = cabeceraColumna.getAbajo();

        while (actual != null && actual.esDato() && actual.getFila() < nuevo.getFila()) {
            anterior = actual;
            actual = actual.getAbajo();
        }

        nuevo.setArriba(anterior);
        nuevo.setAbajo(actual);
        anterior.setAbajo(nuevo);
        if (actual != null) {
            actual.setArriba(nuevo);
        }
    }

    private void desenlazarNodo(Nodo nodo) {
        if (nodo.getIzquierda() != null) {
            nodo.getIzquierda().setDerecha(nodo.getDerecha());
        }
        if (nodo.getDerecha() != null) {
            nodo.getDerecha().setIzquierda(nodo.getIzquierda());
        }
        if (nodo.getArriba() != null) {
            nodo.getArriba().setAbajo(nodo.getAbajo());
        }
        if (nodo.getAbajo() != null) {
            nodo.getAbajo().setArriba(nodo.getArriba());
        }
        nodo.setArriba(null);
        nodo.setAbajo(null);
        nodo.setIzquierda(null);
        nodo.setDerecha(null);
    }

    private void eliminarCabeceraSiVacia(Nodo cabecera) {
        if (!cabecera.esCabeceraFila() && !cabecera.esCabeceraColumna()) {
            return;
        }
        if (cabecera.getDerecha() != null || cabecera.getAbajo() != null) {
            return;
        }

        if (cabecera.esCabeceraFila()) {
            if (cabecera.getArriba() == raiz) {
                raiz.setAbajo(cabecera.getAbajo());
            } else if (cabecera.getArriba() != null) {
                cabecera.getArriba().setAbajo(cabecera.getAbajo());
            }
            if (cabecera.getAbajo() != null) {
                cabecera.getAbajo().setArriba(cabecera.getArriba());
            }
        } else {
            if (cabecera.getIzquierda() == raiz) {
                raiz.setDerecha(cabecera.getDerecha());
            } else if (cabecera.getIzquierda() != null) {
                cabecera.getIzquierda().setDerecha(cabecera.getDerecha());
            }
            if (cabecera.getDerecha() != null) {
                cabecera.getDerecha().setIzquierda(cabecera.getIzquierda());
            }
        }
    }

    /**
     * Par fila/columna con el vehículo encontrado.
     */
    public static class ResultadoBusqueda {

        private final int fila;
        private final int columna;
        private final Vehiculo vehiculo;

        public ResultadoBusqueda(int fila, int columna, Vehiculo vehiculo) {
            this.fila = fila;
            this.columna = columna;
            this.vehiculo = vehiculo;
        }

        public int getFila() {
            return fila;
        }

        public int getColumna() {
            return columna;
        }

        public Vehiculo getVehiculo() {
            return vehiculo;
        }

        @Override
        public String toString() {
            return "Posición (" + fila + ", " + columna + ") -> " + vehiculo;
        }
    }
}
