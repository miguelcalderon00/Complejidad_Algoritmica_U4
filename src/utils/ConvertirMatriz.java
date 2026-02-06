package utils;

public class ConvertirMatriz {

    public static int[] aArreglo(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;

        int[] arreglo = new int[filas * columnas];
        int k = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                arreglo[k++] = matriz[i][j];
            }
        }
        return arreglo;
    }
}
