package ordenamientos;

/**
 * Shell Sort.
 * Complejidad temporal (depende de gaps):
 *  - Promedio aprox: O(n^(3/2)) a O(n log^2 n)
 *  - Peor caso: O(n^2)
 * Complejidad espacial: O(1)
 */
public class ShellSort {

    public static void ordenar(int[] arreglo) {
        int n = arreglo.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arreglo[i];
                int j = i;

                while (j >= gap && arreglo[j - gap] > temp) {
                    arreglo[j] = arreglo[j - gap];
                    j -= gap;
                }
                arreglo[j] = temp;
            }
        }
    }
}

