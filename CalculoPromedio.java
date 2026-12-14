import java.util.Scanner;

public class CalculoPromedio {

    public static double[] pedirCalificaciones(Scanner scanner, int cantidad) {
        double[] notas = new double[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa la calificación " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        return notas;
    }

    public static double calcularPromedio(double[] notas) {
        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.length;
    }

    public static void mostrarResultado(String nombre, double promedio) {
        System.out.println("\n--- Resultado ---");
        System.out.printf("Promedio obtenido: %.2f%n", promedio);

        if (promedio < 70) {
            System.out.println("Ud. " + nombre + " está reprobado.");
        } else {
            System.out.println("Ud. " + nombre + " está aprobado.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Solicitar datos básicos
        System.out.print("Ingresa el nombre del alumno: ");
        String nombre = scanner.nextLine();

        System.out.print("¿Cuántas calificaciones deseas ingresar?: ");
        int cantidad = scanner.nextInt();

        // 2. Llamar a los métodos para procesar la información
        double[] calificaciones = pedirCalificaciones(scanner, cantidad);
        double promedio = calcularPromedio(calificaciones);
        mostrarResultado(nombre, promedio);

        scanner.close();
    }
}