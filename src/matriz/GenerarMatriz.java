package matriz;

import java.util.Random;

/**
 * Genera una matriz 2D de números enteros aleatorios
 * positivos y negativos.
 */
public class GenerarMatriz {

    public static int[][] generar(int filas, int columnas) {
        int[][] matriz = new int[filas][columnas];
        Random random = new Random();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                // Rango de -1000 a 1000
                matriz[i][j] = random.nextInt(2001) - 1000;
            }
        }
        return matriz;
    }
}
