package busquedas;

/**
 * Implementa la búsqueda por interpolación.
 * Requiere un arreglo ordenado.
 */
public class BusquedaInterpolacion {

    public static boolean buscar(int[] arreglo, int valor) {

        int low = 0;
        int high = arreglo.length - 1;

        while (low <= high && valor >= arreglo[low] && valor <= arreglo[high]) {

            if (arreglo[high] == arreglo[low]) {
                if (arreglo[low] == valor) {
                    return true;
                } else {
                    return false;
                }
            }

            // Fórmula de interpolación
            int pos = low + (int) (((double)(high - low) /
                    (arreglo[high] - arreglo[low])) * (valor - arreglo[low]));

            if (arreglo[pos] == valor) {
                return true;
            }

            if (arreglo[pos] < valor) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return false;
    }
}
