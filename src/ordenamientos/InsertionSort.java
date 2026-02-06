package ordenamientos;

/**
 * Algoritmo Insertion Sort.
 * Complejidad temporal:
 *  - Mejor caso: O(n)
 *  - Caso promedio: O(n^2)
 *  - Peor caso: O(n^2)
 * Complejidad espacial: O(1)
 */
public class InsertionSort {

    public static void ordenar(int[] arreglo) {
        int n = arreglo.length;

        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            int j = i - 1;

            // Mover elementos mayores que la clave
            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = clave;
        }
    }
}

