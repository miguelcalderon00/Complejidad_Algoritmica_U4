package busquedas;

/**
 * Implementa la búsqueda binaria en un arreglo ORDENADO.
 */
public class BusquedaBinaria {

    public static boolean buscar(int[] arreglo, int valor) {

        int izquierda = 0;
        int derecha = arreglo.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            if (arreglo[medio] == valor) {
                return true;
            } else if (arreglo[medio] < valor) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return false;
    }
}
