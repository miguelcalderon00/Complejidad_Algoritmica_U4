package busquedas;

/**
 * Implementa la búsqueda secuencial sobre una matriz 2D.
 */
public class BusquedaSecuencial {

    public static boolean buscar(int[][] matriz, int valor) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return true; // Elemento encontrado
                }
            }
        }
        return false; // Elemento no encontrado
    }
}
