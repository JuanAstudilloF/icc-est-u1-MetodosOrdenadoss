import java.util.Arrays;

public class MetodoSeleccion {

    public static int[][] ordenarAscendente(int[] arreglo, boolean ascendente, boolean pasos) {
        int[] arr = arreglo.clone();
        int n = arr.length;
        int comparaciones = 0, cambios = 0;

        for (int i = 0; i < n - 1; i++) {
            int indice = i;
            for (int j = i + 1; j < n; j++) {
                comparaciones++;
                if ((ascendente && arr[j] < arr[indice]) || (!ascendente && arr[j] > arr[indice])) {
                    indice = j;
                }
            }
            if (indice != i) {
                int temp = arr[i];
                arr[i] = arr[indice];
                arr[indice] = temp;
                cambios++;
            }
            if (pasos) imprimirArreglo(arr);
        }
        return new int[][] { arr, { comparaciones, cambios } };
    }

    public static void imprimirArreglo(int[] arreglo) {
        System.out.println(Arrays.toString(arreglo));
    }
}
