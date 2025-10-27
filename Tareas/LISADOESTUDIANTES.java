import java.util.Scanner;

public class LISADOESTUDIANTES {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el numero de estudiantes: ");
        int N = scanner.nextInt();

        int aprobados = 0;
        int i = 1;

        // Bucle para ingresar calificaciones de cada estudiante
        while (i <= N) {
            System.out.print("Ingrese la calificación del estudiante " + i + " (0-12): ");
            double calificacion = scanner.nextDouble();

            if (calificacion >= 5) {
                System.out.println("El estudiante aprueba");
                aprobados++;
            } else {
                System.out.println("El estudiante reprueba");
            }

            i++; // Avanzamos al siguiente estudiante
        }

        System.out.println("Número total de aprobados: " + aprobados);

        scanner.close();
    }
}