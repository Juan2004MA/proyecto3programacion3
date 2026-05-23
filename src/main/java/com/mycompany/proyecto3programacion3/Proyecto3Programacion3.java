package com.mycompany.proyecto3programacion3;

import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola para gestionar vehículos en una matriz ortogonal.
 */
public class Proyecto3Programacion3 {

    private static final MatrizOrtogonal MATRIZ = new MatrizOrtogonal();
    private static final Scanner ENTRADA = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatosEjemplo();
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            String opcion = ENTRADA.nextLine().trim();
            switch (opcion) {
                case "1" -> insertarVehiculo();
                case "2" -> buscarPorPosicion();
                case "3" -> buscarPorCriterios();
                case "4" -> eliminarVehiculo();
                case "5" -> System.out.println(MATRIZ.imprimirEstructura());
                case "0" -> salir = true;
                default -> System.out.println("Opción no válida.");
            }
            System.out.println();
        }

        System.out.println("Programa finalizado.");
    }

    private static void mostrarMenu() {
        System.out.println("=== Parqueadero - Matriz Ortogonal ===");
        System.out.println("1. Insertar vehículo");
        System.out.println("2. Buscar por posición (fila, columna)");
        System.out.println("3. Buscar por criterios (placa, color, línea, modelo, propietario)");
        System.out.println("4. Eliminar vehículo por posición");
        System.out.println("5. Mostrar matriz");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private static void insertarVehiculo() {
        try {
            System.out.print("Fila: ");
            int fila = Integer.parseInt(ENTRADA.nextLine().trim());
            System.out.print("Columna: ");
            int columna = Integer.parseInt(ENTRADA.nextLine().trim());

            Vehiculo vehiculo = leerVehiculo();
            if (MATRIZ.insertar(fila, columna, vehiculo)) {
                System.out.println("Vehículo insertado correctamente.");
            } else {
                System.out.println("No se pudo insertar (celda ocupada o datos inválidos).");
            }
        } catch (NumberFormatException e) {
            System.out.println("Fila y columna deben ser números enteros.");
        }
    }

    private static void buscarPorPosicion() {
        try {
            System.out.print("Fila: ");
            int fila = Integer.parseInt(ENTRADA.nextLine().trim());
            System.out.print("Columna: ");
            int columna = Integer.parseInt(ENTRADA.nextLine().trim());

            Vehiculo v = MATRIZ.buscarPorPosicion(fila, columna);
            if (v != null) {
                System.out.println("Encontrado en (" + fila + ", " + columna + "): " + v);
            } else {
                System.out.println("No hay vehículo en esa posición.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Fila y columna deben ser números enteros.");
        }
    }

    private static void buscarPorCriterios() {
        System.out.println("Deje en blanco los campos que no desee usar como filtro.");
        CriterioBusqueda criterio = new CriterioBusqueda();
        criterio.setPlaca(leerOpcional("Placa"));
        criterio.setColor(leerOpcional("Color"));
        criterio.setLinea(leerOpcional("Línea"));
        criterio.setModelo(leerOpcional("Modelo"));
        criterio.setPropietario(leerOpcional("Propietario"));

        if (!criterio.tieneAlgunCriterio()) {
            System.out.println("Debe indicar al menos un criterio de búsqueda.");
            return;
        }

        List<MatrizOrtogonal.ResultadoBusqueda> resultados = MATRIZ.buscar(criterio);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron coincidencias.");
        } else {
            System.out.println("Resultados (" + resultados.size() + "):");
            resultados.forEach(r -> System.out.println("  " + r));
        }
    }

    private static void eliminarVehiculo() {
        try {
            System.out.print("Fila: ");
            int fila = Integer.parseInt(ENTRADA.nextLine().trim());
            System.out.print("Columna: ");
            int columna = Integer.parseInt(ENTRADA.nextLine().trim());

            if (MATRIZ.eliminar(fila, columna)) {
                System.out.println("Vehículo eliminado.");
            } else {
                System.out.println("No hay vehículo en esa posición.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Fila y columna deben ser números enteros.");
        }
    }

    private static Vehiculo leerVehiculo() {
        System.out.print("Placa: ");
        String placa = ENTRADA.nextLine().trim();
        System.out.print("Color: ");
        String color = ENTRADA.nextLine().trim();
        System.out.print("Línea: ");
        String linea = ENTRADA.nextLine().trim();
        System.out.print("Modelo: ");
        String modelo = ENTRADA.nextLine().trim();
        System.out.print("Propietario: ");
        String propietario = ENTRADA.nextLine().trim();
        return new Vehiculo(placa, color, linea, modelo, propietario);
    }

    private static String leerOpcional(String nombreCampo) {
        System.out.print(nombreCampo + " (opcional): ");
        return ENTRADA.nextLine().trim();
    }

    private static void cargarDatosEjemplo() {
        MATRIZ.insertar(0, 1, new Vehiculo("ABC123", "Rojo", "Toyota", "2020", "Ana López"));
        MATRIZ.insertar(2, 0, new Vehiculo("XYZ789", "Azul", "Mazda", "2018", "Carlos Ruiz"));
        MATRIZ.insertar(2, 3, new Vehiculo("DEF456", "Negro", "Kia", "2022", "María Pérez"));
        MATRIZ.insertar(5, 2, new Vehiculo("GHI321", "Blanco", "Chevrolet", "2019", "Luis Gómez"));
    }
}
