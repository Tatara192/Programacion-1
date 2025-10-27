import java.util.Scanner;

public class TorneoNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        int totalNumeros = 0, pares = 0, impares = 0, primos = 0;
        int suma = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int ultimoNumero = 0;
        boolean datosIngresados = false;

        do {
            System.out.println("x.=== TORNEO DE NÚMEROS ===");
            System.out.println("1. Ingresar número");
            System.out.println("2. Ver estadísticas");
            System.out.println("3. Reiniciar datos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: // Ingresar número
                    System.out.print("Ingrese un número entero positivo: ");
                    int num = sc.nextInt();

                    if (num <= 0) {
                        System.out.println("Error: el número debe ser positivo.");
                    } else {
                        // Actualizar estadísticas
                        totalNumeros++;
                        suma += num;
                        ultimoNumero = num;
                        datosIngresados = true;

                        // Par o impar
                        if (num % 2 == 0) pares++;
                        else impares++;

                        // Máximo y mínimo
                        if (num > max) max = num;
                        if (num < min) min = num;

                        // Contar si es primo
                        if (esPrimo(num)) primos++;

                        System.out.println("Número ingresado correctamente.");
                    }
                    break;

                case 2: // Ver estadísticas
                    if (!datosIngresados) {
                        System.out.println("No hay datos registrados todavía.");
                    } else {
                        double promedio = (double) suma / totalNumeros;
                        int sumaDigitos = sumaDeDigitos(ultimoNumero);

                        System.out.println("--- ESTADÍSTICAS ---");
                        System.out.println("Total de números: " + totalNumeros);
                        System.out.println("Cantidad de pares: " + pares);
                        System.out.println("Cantidad de impares: " + impares);
                        System.out.println("Número máximo: " + max);
                        System.out.println("Número mínimo: " + min);
                        System.out.println("Suma total: " + suma);
                        System.out.printf("Promedio: %.2f%n", promedio);
                        System.out.println("Cantidad de primos: " + primos);
                        System.out.println("Suma de los dígitos del último número: " + sumaDigitos);
                    }
                    break;

                case 3: // Reiniciar datos
                    totalNumeros = pares = impares = primos = suma = 0;
                    max = Integer.MIN_VALUE;
                    min = Integer.MAX_VALUE;
                    ultimoNumero = 0;
                    datosIngresados = false;
                    System.out.println("Datos reiniciados correctamente.");
                    break;

                case 4: // Salir
                    System.out.println("Saliendo del programa... ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 4);

        sc.close();
    }

    // Método para verificar si un número es primo
    public static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Método para sumar los dígitos de un número
    public static int sumaDeDigitos(int n) {
        int suma = 0;
        while (n > 0) {
            suma += n % 10;
            n /= 10;
        }
        return suma;
    }
}
