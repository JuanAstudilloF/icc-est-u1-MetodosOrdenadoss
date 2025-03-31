import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int[] arreglo = { 10, 9, 21, 5, 15, 2, -1, 0 };
            System.out.println("Arreglo original: " + Arrays.toString(arreglo));

            System.out.println("Seleccione el método de ordenamiento: ");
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
                    System.out.println("Opción no válida.");
                    System.exit(0);
            }

            // Asignamos el arreglo ordenado a la variable arreglo para imprimirlo correctamente
            arreglo = resultados[0];

            System.out.println("Arreglo ordenado: " + Arrays.toString(arreglo));
            System.out.println("Comparaciones: " + resultados[1][0] + ", Cambios: " + resultados[1][1]);
        }
    }
}
