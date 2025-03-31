package MetodoSeleccion;

import java.util.Arrays;

public class MetodoBurbujaMejorado {

    public static int[][] ordenarAscendente(int[] arreglo, boolean ascendente, boolean pasos) {
        int[] arr = arreglo.clone();
        int n = arr.length;
        int comparaciones = 0, cambios = 0;
        boolean intercambio;

        for (int i = 0; i < n - 1; i++) {
            intercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if ((ascendente && arr[j] > arr[j + 1]) || (!ascendente && arr[j] < arr[j + 1])) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    cambios++;
                    intercambio = true;
                }
            }
            if (pasos) imprimirArreglo(arr);
            if (!intercambio) break;
        }
        return new int[][] { arr, { comparaciones, cambios } };
    }

    public static void imprimirArreglo(int[] arreglo) {
        System.out.println(Arrays.toString(arreglo));
    }

}
