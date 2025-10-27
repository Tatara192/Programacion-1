import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int CLAVE = 1234;
        int SALDOINICIAL = 800000;
        int claveUsuario;
        int retiro;
        int nuevoSaldo;
        int intentos = 0;
        boolean acceso = false;

        // Permitir hasta 3 intentos para ingresar la clave
        while (intentos < 3 && !acceso) {
            System.out.print("Ingrese su clave: ");
            claveUsuario = sc.nextInt();

            if (claveUsuario == CLAVE) {
                acceso = true;
                System.out.println("Bienvenido al cajero de la Uniajc");
            } else {
                intentos++;
                System.out.println("Clave incorrecta. Intento " + intentos + " de 3.");
            }
        }

        // Si la clave fue correcta, continuar con el proceso
        if (acceso) {
            System.out.print("Digite la cantidad a retirar: ");
            retiro = sc.nextInt();

            // Si el retiro es mayor a 200000, se cobra una comisión de 2000
            if (retiro > 200000) {
                retiro = retiro + 2000;
                // System.out.println("Se ha aplicado un costo de transacción de $2000.");

                // Verificar si el saldo alcanza
                if (retiro <= SALDOINICIAL) {
                    nuevoSaldo = SALDOINICIAL - retiro;
                    System.out.println("Su saldo actual es: $" + nuevoSaldo + " ¡Muchas Gracias!");
                } else {
                    System.out.println("El valor solicitado (más costo si aplica) es mayor al saldo disponible.");
                }
            } else {
                
            }
        } else {
            System.out.println("Demasiados intentos fallidos. Tarjeta bloqueada por lacra papi.");
        }

        sc.close();
    }
}
