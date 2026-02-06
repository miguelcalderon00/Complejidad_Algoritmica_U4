package ordenamientos;

/**
 * Counting Sort para enteros en rango conocido.
 * Complejidad temporal: O(n + k)
 * Complejidad espacial: O(k)
 * (k = rango de valores)
 */
public class CountingSort {

    public static void ordenar(int[] arreglo, int min, int max) {

        int rango = max - min + 1;
        int[] conteo = new int[rango];

        // Contar ocurrencias
        for (int v : arreglo) {
            conteo[v - min]++;
        }

        // Reconstruir arreglo ordenado
        int idx = 0;
        for (int i = 0; i < rango; i++) {
            while (conteo[i] > 0) {
                arreglo[idx++] = i + min;
                conteo[i]--;
            }
        }
    }
}

