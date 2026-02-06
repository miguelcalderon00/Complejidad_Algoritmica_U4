package ordenamientos;

/**
 * Algoritmo Merge Sort (Divide y Vencerás).
 * Complejidad temporal:
 *  - Mejor caso: O(n log n)
 *  - Caso promedio: O(n log n)
 *  - Peor caso: O(n log n)
 * Complejidad espacial: O(n)
 */
public class MergeSort {

    public static void ordenar(int[] arreglo) {
        if (arreglo.length < 2) {
            return;
        }
        int mitad = arreglo.length / 2;

        int[] izquierda = new int[mitad];
        int[] derecha = new int[arreglo.length - mitad];

        for (int i = 0; i < mitad; i++) {
            izquierda[i] = arreglo[i];
        }
        for (int i = mitad; i < arreglo.length; i++) {
            derecha[i - mitad] = arreglo[i];
        }

        ordenar(izquierda);
        ordenar(derecha);
        mezclar(arreglo, izquierda, derecha);
    }

    private static void mezclar(int[] arreglo, int[] izquierda, int[] derecha) {
        int i = 0, j = 0, k = 0;

        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i] <= derecha[j]) {
                arreglo[k++] = izquierda[i++];
            } else {
                arreglo[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            arreglo[k++] = izquierda[i++];
        }
        while (j < derecha.length) {
            arreglo[k++] = derecha[j++];
        }
    }
}
