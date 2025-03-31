package MetodoSeleccion;

import java.util.Arrays;
import java.util.Scanner;

public class APP {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int[] arreglo = { 12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3, 27, -30, 14, 7, -1, 41, 20, -11, 8};
            System.out.println("Arreglo original:" + Arrays.toString(arreglo));

            System.out.println("Seleccione el metodo de ordenamiento:");
            System.out.println("1. Burbuja\n2. Selección\n3. Inserción\n4. Burbuja Mejorado");
            int opcion = scanner.nextInt();

            System.out.println("Ordenar en forma ascendente? (true/false): ");
            boolean ascendente = scanner.nextBoolean();

            System.out.println("Mostrar pasos intermedios? (true/false): ");
            boolean pasos = scanner.nextBoolean();

            int[][] resultados = {};

            switch (opcion) {
                case 1:
                    resultados = MetodoBurbuja.ordenarAscendente(arreglo, ascendente, pasos);
                    break;
                case 2:
                    resultados = MetodoSeleccion.ordenarAscendente(arreglo, ascendente, pasos);
                    break;
                case 3:
                    resultados = MetodoInsercion.ordenarAscendente(arreglo, ascendente, pasos);
                    break;
                case 4:
                    resultados = MetodoBurbujaMejorado.ordenarAscendente(arreglo, ascendente, pasos);
                    break;
                default:
                    System.out.println("Opcion no valida");
                    System.exit(0);
            }

            arreglo = resultados[0];

            System.out.println("Arreglo ordenado:" + Arrays.toString(arreglo));
            System.out.println("Comparaciones:" + resultados[1][0] + ", cambios:" + resultados[1][1]);
        }
    }
}
