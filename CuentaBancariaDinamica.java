import java.util.*;

public class CuentaBancariaDinamica {
    double saldo = 0;
    double prestamo = 0;

    public void Deposito(double dinero) {
        if (dinero > 0) {
            if (prestamo > 0) {
                double abono = dinero * 0.10;

                if (abono > prestamo) {
                    abono = prestamo;
                }

                prestamo -= abono;
                double restante = dinero - abono;
                saldo += restante;

                System.out.println("Depósito exitoso.");
                System.out.println("Se descontó $" + abono + " (10%) para el pago de tu préstamo.");
                System.out.println("Se abonó $" + restante + " a tu saldo.");
                System.out.println("Saldo actual: $" + saldo + " | Préstamo pendiente: $" + prestamo);
            } else {
                saldo += dinero;
                System.out.println("¡Depósito exitoso! Tu saldo actual es: $" + saldo);
            }
        } else {
            System.out.println("El depósito debe ser mayor a 0.");
        }
    }

    public void Retiro(double dinero) {
        if (dinero > 0) {
            if (saldo >= dinero) {
                saldo -= dinero;
                System.out.println("¡Retiro exitoso! Se retiraron $" + dinero + ". Saldo restante: $" + saldo);
            } else {
                System.out.println("No hay fondos suficientes.");
            }
        } else {
            System.out.println("Retira una cantidad mayor que cero.");
        }
    }

    public void verSaldo() {
        System.out.println("Saldo disponible: $" + saldo);
        System.out.println("Deuda de préstamo actual: $" + prestamo);
    }

    public void Prestamo() {
        if (prestamo > 0) {
            System.out.println("Ya tienes un préstamo activo de $" + prestamo + ". Liquídalo antes de pedir otro.");
        } else if (saldo > 0) {
            double autorizado = saldo / 2;
            prestamo = autorizado;
            saldo += autorizado;
            System.out.println("¡Préstamo autorizado por $" + autorizado + "!");
            System.out.println("Se ha sumado a tu cuenta. Tu nuevo saldo es: $" + saldo);
        } else {
            System.out.println("No tienes préstamos autorizados porque tu saldo es $0.");
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        CuentaBancariaDinamica miCuenta = new CuentaBancariaDinamica();
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n=== CAJERO AUTOMÁTICO ===");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Solicitar un préstamo");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("¿Cuánto deseas ingresar a la cuenta?: ");
                    double ingreso = teclado.nextDouble();
                    miCuenta.Deposito(ingreso);
                    break;

                case 2:
                    System.out.print("¿Cuánto deseas retirar de la cuenta?: ");
                    double retiro = teclado.nextDouble();
                    miCuenta.Retiro(retiro);
                    break;

                case 3:
                    miCuenta.verSaldo();
                    break;

                case 4:
                    miCuenta.Prestamo();
                    break;

                case 5:
                    System.out.println("Saliendo del programa... ¡Gracias por usar el cajero!");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor elige del 1 al 5.");
            }
        }

        teclado.close();
    }
}