package utils;

import java.util.Arrays;

import matriz.GenerarMatriz;
import busquedas.BusquedaSecuencial;
import busquedas.BusquedaBinaria;
import busquedas.BusquedaInterpolacion;

import ordenamientos.BubbleSort;
import ordenamientos.MergeSort;
import ordenamientos.ShellSort;
import ordenamientos.CountingSort;
import ordenamientos.RadixSort;

public class Main {

    public static void main(String[] args) {

        int[][] matriz = GenerarMatriz.generar(1000, 1000);

        int x = matriz[500][500];
        int y = -x;

        System.out.println("Matriz generada.");
        System.out.println("x = " + x + " | -x = " + y);

        boolean secX = BusquedaSecuencial.buscar(matriz, x);
        boolean secY = BusquedaSecuencial.buscar(matriz, y);

        System.out.println("\n[Búsqueda Secuencial]");
        System.out.println("Buscar x: " + secX);
        System.out.println("Buscar -x: " + secY);

        int[] arreglo = ConvertirMatriz.aArreglo(matriz);
        Arrays.sort(arreglo);

        boolean binX = BusquedaBinaria.buscar(arreglo, x);
        boolean binY = BusquedaBinaria.buscar(arreglo, y);

        System.out.println("\n[Búsqueda Binaria]");
        System.out.println("Buscar x: " + binX);
        System.out.println("Buscar -x: " + binY);

        boolean intX = BusquedaInterpolacion.buscar(arreglo, x);
        boolean intY = BusquedaInterpolacion.buscar(arreglo, y);

        System.out.println("\n[Búsqueda por Interpolación]");
        System.out.println("Buscar x: " + intX);
        System.out.println("Buscar -x: " + intY);

        // Bubble Sort
        int[] copiaBubble = arreglo.clone();
        BubbleSort.ordenar(copiaBubble);

        System.out.println("\n[Bubble Sort]");
        System.out.println("Primer elemento: " + copiaBubble[0]);
        System.out.println("Último elemento: " + copiaBubble[copiaBubble.length - 1]);

        // Merge Sort
        int[] copiaMerge = arreglo.clone();
        MergeSort.ordenar(copiaMerge);

        System.out.println("\n[Merge Sort]");
        System.out.println("Primer elemento: " + copiaMerge[0]);
        System.out.println("Último elemento: " + copiaMerge[copiaMerge.length - 1]);

        // Shell Sort
        int[] copiaShell = arreglo.clone();
        ShellSort.ordenar(copiaShell);

        System.out.println("\n[Shell Sort]");
        System.out.println("Primer elemento: " + copiaShell[0]);
        System.out.println("Último elemento: " + copiaShell[copiaShell.length - 1]);

        // Counting Sort (rango conocido: -1000 a 1000)
        int[] copiaCounting = arreglo.clone();
        CountingSort.ordenar(copiaCounting, -1000, 1000);

        System.out.println("\n[Counting Sort]");
        System.out.println("Primer elemento: " + copiaCounting[0]);
        System.out.println("Último elemento: " + copiaCounting[copiaCounting.length - 1]);

        // Radix Sort (maneja negativos)
        int[] copiaRadix = arreglo.clone();
        RadixSort.ordenar(copiaRadix);

        System.out.println("\n[Radix Sort]");
        System.out.println("Primer elemento: " + copiaRadix[0]);
        System.out.println("Último elemento: " + copiaRadix[copiaRadix.length - 1]);
    }
}
