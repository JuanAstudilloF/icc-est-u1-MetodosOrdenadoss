package MetodoSeleccion;

import java.util.Arrays;

public class MetodoSeleccion {

    public static int[][] ordenarAscendente(int[] arreglo, boolean ascendente, boolean pasos) {
        int[] arr = arreglo.clone();
        int n = arr.length;
        int comparaciones = 0, cambios = 0;

        for (int i = 1; i < n; i++) {
            int clave = arr[i];
            int j = i - 1;
            while (j >= 0 && ((ascendente && arr[j] > clave) || (!ascendente && arr[j] < clave))) {
                arr[j + 1] = arr[j];
                j--;
                comparaciones++;
                cambios++;
            }
            arr[j + 1] = clave;
            cambios++;
            if (pasos) imprimirArreglo(arr);
        }
        return new int[][] { arr, { comparaciones, cambios } };
    }

    public static void imprimirArreglo(int[] arreglo) {
        System.out.println(Arrays.toString(arreglo));
    }
}
