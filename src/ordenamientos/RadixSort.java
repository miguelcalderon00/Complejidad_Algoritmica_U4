package ordenamientos;

import java.util.Arrays;

/**
 * Radix Sort (LSD) para enteros.
 * Maneja negativos separando negativos/positivos.
 * Complejidad temporal: O(d*(n + b)) ~ O(d*n)
 * Complejidad espacial: O(n)
 */
public class RadixSort {

    public static void ordenar(int[] arreglo) {
        // Separar negativos y no negativos
        int negCount = 0;
        for (int v : arreglo) {
            if (v < 0) negCount++;
        }

        int[] negativos = new int[negCount];
        int[] positivos = new int[arreglo.length - negCount];

        int ni = 0, pi = 0;
        for (int v : arreglo) {
            if (v < 0) negativos[ni++] = -v; // guardamos en positivo para ordenar
            else positivos[pi++] = v;
        }

        radixLSD(negativos);
        radixLSD(positivos);

        // Reconstruir: negativos van primero en orden inverso (más negativo a menos negativo)
        int idx = 0;
        for (int i = negativos.length - 1; i >= 0; i--) {
            arreglo[idx++] = -negativos[i];
        }
        for (int v : positivos) {
            arreglo[idx++] = v;
        }
    }

    private static void radixLSD(int[] arr) {
        if (arr.length == 0) return;

        int max = Arrays.stream(arr).max().orElse(0);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingPorDigito(arr, exp);
        }
    }

    private static void countingPorDigito(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int v : arr) {
            int dig = (v / exp) % 10;
            count[dig]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int dig = (arr[i] / exp) % 10;
            output[count[dig] - 1] = arr[i];
            count[dig]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }
}

