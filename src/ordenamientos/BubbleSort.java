package ordenamientos;

/**
 * Implementación del algoritmo Bubble Sort.
 * Complejidad temporal:
 *  - Mejor caso: O(n)
 *  - Peor caso: O(n^2)
 *  - Caso promedio: O(n^2)
 * Complejidad espacial: O(1)
 */
public class BubbleSort {

    public static void ordenar(int[] arreglo) {
        int n = arreglo.length;
        boolean intercambio;

        for (int i = 0; i < n - 1; i++) {
            intercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambio
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambio = true;
                }
            }

            // Si no hubo intercambios, el arreglo ya está ordenado
            if (!intercambio) {
                break;
            }
        }
    }
}
