# Aparcamiento y cuadrado mágico

Actividad T3.1 · Primer repositorio — Entornos de Desarrollo.

## Descripción

Programa en Java que controla la ocupación de un aparcamiento de 3 plantas con 5 plazas por planta (15 plazas en total). Los datos se guardan en una matriz de 3 × 5.

- `0`: plaza libre.
- `1`: plaza ocupada.

El programa pide el estado de cada plaza y vuelve a pedirlo si el valor no es 0 o 1. También rechaza las entradas que no son números enteros. Después muestra el estado de cada planta, sus plazas libres, el total de plazas libres y ocupadas y la planta con más plazas libres. En caso de empate, muestra la primera planta con el máximo número de plazas libres.

## Requisitos

- Tener instalado el JDK de Java.
- Tener disponibles los comandos `javac` y `java` en la terminal.

## Compilación y ejecución

Abre la terminal en la carpeta donde se encuentra `Parking.java`.

1. Compila el programa:

   ```bash
   javac Parking.java
   ```

2. Ejecuta el programa:

   ```bash
   java Parking
   ```

3. Introduce los 15 valores del aparcamiento (0 o 1). Puedes escribirlos uno a uno o separados por espacios.
4. Después del resultado del aparcamiento, introduce el tamaño del cuadrado mágico y los valores de su matriz.

## Ejemplo de ejecución

Valores del aparcamiento, por orden de planta:

```text
0 1 1 0 1
0 1 1 0 1
0 1 0 1 0
```

Resultado:

```text
Estado del aparcamiento:
Planta 1: 0 1 1 0 1 | Plazas libres: 2
Planta 2: 0 1 1 0 1 | Plazas libres: 2
Planta 3: 0 1 0 1 0 | Plazas libres: 3

Total plazas libres: 7
Total plazas ocupadas: 8
Planta con mas plazas libres: 3 (3 plazas)
```

## Ampliación: cuadrado mágico N × N

Al terminar la parte del aparcamiento, el programa pide un tamaño entero positivo y los valores enteros de una matriz cuadrada. Comprueba si todas las filas, columnas y las dos diagonales tienen la misma suma.

Ejemplo de entrada para un cuadrado de tamaño 3:

```text
8 1 6
3 5 7
4 9 2
```

Resultado:

```text
Es un cuadrado magico.
Suma magica: 15
```

Si las sumas no coinciden, muestra:

```text
No es un cuadrado magico.
```

## Métodos del programa

| Método | Función |
| --- | --- |
| `main()` | Crea la matriz y el Scanner, llama a los métodos y cierra el Scanner. |
| `leerParking()` | Pide los datos de las plazas y valida las entradas. |
| `mostrarParking()` | Muestra la ocupación, calcula los totales y busca la planta con más plazas libres. |
| `cuadradoMagico()` | Lee una matriz cuadrada y comprueba las sumas de sus filas, columnas y diagonales. |
