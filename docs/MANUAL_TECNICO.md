# Manual técnico — Matriz ortogonal (Proyecto III)

## Arquitectura

```
com.mycompany.proyecto3programacion3
├── Vehiculo.java              # Modelo de datos del vehículo
├── Nodo.java                  # Nodo con 4 enlaces (lista ortogonal)
├── CriterioBusqueda.java      # Filtros opcionales para búsqueda
├── MatrizOrtogonal.java       # Lógica insertar / buscar / eliminar
└── Proyecto3Programacion3.java # Menú de consola (main)
```

## Estructura de datos

### Lista ortogonal

La **matriz ortogonal** (también llamada lista ortogonal) representa una matriz dispersa con listas enlazadas:

- **Nodo raíz (`i`)**: punto de entrada.
  - `derecha` → cadena de **cabeceras de columna** (0, 1, 2, …).
  - `abajo` → cadena de **cabeceras de fila** (0, 1, 2, …).
- **Cabecera de fila**: nodo sin vehículo; `derecha` enlaza los **nodos de datos** de esa fila ordenados por columna.
- **Cabecera de columna**: nodo sin vehículo; `abajo` enlaza los **nodos de datos** de esa columna ordenados por fila.
- **Nodo de datos**: almacena `Vehiculo` y coordenadas `(fila, columna)`; participa en **dos listas** a la vez mediante `izquierda`/`derecha` (fila) y `arriba`/`abajo` (columna).

Ventaja: en una matriz 10×10 con 24 celdas ocupadas solo existen 24 nodos de datos más las cabeceras necesarias, no 100 celdas en memoria.

### Complejidad aproximada

| Operación | Complejidad |
|-----------|---------------|
| Insertar  | O(r + c) recorriendo cabeceras de fila y columna |
| Buscar por posición | O(número de nodos en la fila) |
| Buscar por criterio | O(k) con k = total de vehículos almacenados |
| Eliminar  | O(número de nodos en la fila) + reparación de enlaces |

## Compilación y ejecución

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=com.mycompany.proyecto3programacion3.Proyecto3Programacion3
```

Clase principal configurada en `pom.xml`:

```xml
<exec.mainClass>com.mycompany.proyecto3programacion3.Proyecto3Programacion3</exec.mainClass>
```

## Invariantes

1. Las cabeceras de fila están ordenadas por índice de fila (enlace `abajo`).
2. Las cabeceras de columna están ordenadas por índice de columna (enlace `derecha`).
3. En cada fila, los nodos de datos están ordenados por columna (`derecha`).
4. En cada columna, los nodos de datos están ordenados por fila (`abajo`).
5. Solo puede haber **un** vehículo por par `(fila, columna)`.

## Referencia

- Estructuras de datos: [Wikipedia — Estructura de datos](https://es.wikipedia.org/wiki/Estructura_de_datos)
- Lista ortogonal / matriz dispersa: ver literatura de Estructuras de Datos (matrices sparse con listas cruzadas).

## Repositorio

El código fuente debe publicarse en un repositorio Git **público** según las condiciones del proyecto académico.
