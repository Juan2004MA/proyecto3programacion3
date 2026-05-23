# Manual de usuario — Parqueadero con matriz ortogonal

## Descripción

Este programa simula un parqueadero representado como **matriz ortogonal**: solo se almacenan las celdas ocupadas (fila, columna) con la información de cada vehículo, sin desperdiciar memoria en espacios vacíos.

Cada vehículo guarda:

| Campo        | Descripción              |
|-------------|--------------------------|
| Placa       | Identificación del auto  |
| Color       | Color del vehículo       |
| Línea       | Marca o línea del modelo |
| Modelo      | Año o modelo             |
| Propietario | Nombre del dueño         |

## Requisitos

- Java 17 o superior (el proyecto está configurado con Java 24 en Maven).
- Maven 3.6+ (opcional si ejecuta desde NetBeans).

## Ejecución

### Desde NetBeans

1. Abra el proyecto `proyecto3Programacion3`.
2. Ejecute la clase principal `Proyecto3Programacion3`.
3. Use el menú en la consola.

### Desde terminal

```bash
cd ruta/al/proyecto3Programacion3
mvn compile exec:java
```

## Menú principal

| Opción | Acción |
|--------|--------|
| 1 | Insertar un vehículo en una fila y columna |
| 2 | Buscar el vehículo en una posición exacta |
| 3 | Buscar por uno o varios criterios (placa, color, etc.) |
| 4 | Eliminar el vehículo de una posición |
| 5 | Mostrar el contenido actual de la matriz |
| 0 | Salir |

## Ejemplos de uso

### Insertar

- Elija opción **1**.
- Indique fila `0` y columna `2`.
- Complete los datos del vehículo.

Si la celda ya tiene un vehículo, el sistema no sobrescribe: debe eliminar primero (opción 4).

### Buscar por posición

- Opción **2**, fila `2`, columna `0` → devuelve el vehículo en esa celda, si existe.

### Buscar por criterios

- Opción **3**.
- Deje en blanco los campos que no quiera filtrar.
- Ejemplo: solo placa `ABC123` encuentra ese vehículo sin importar los demás datos.
- Ejemplo: color `Rojo` y propietario `Ana` (si coincide) reduce los resultados.

### Eliminar

- Opción **4** con la fila y columna del espacio a liberar.

Al iniciar, el programa carga **datos de ejemplo** para que pueda probar las búsquedas de inmediato.
