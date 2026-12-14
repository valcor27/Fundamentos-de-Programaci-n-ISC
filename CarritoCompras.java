import java.util.Scanner;

public class CarritoCompras {
    double subtotal = 0;
    int totalArticulos = 0;

    public void agregarProducto(double precio, int cantidad) {
        if (precio > 0 && cantidad > 0) {
            subtotal += precio * cantidad;
            totalArticulos += cantidad;
            System.out.println("Producto(s) agregado(s). Subtotal actual: $" + subtotal);
        } else {
            System.out.println("El precio y la cantidad deben ser mayores a 0.");
        }
    }

    public double calcularTotalConIVA() {
        return subtotal * 1.16;
    }

    public boolean tieneEnvioGratis() {
        return subtotal >= 500;
    }

    public int calcularPuntos() {
        return (int) (subtotal / 10);
    }

    public String obtenerNivelCliente() {
        if (subtotal >= 1000) {
            return "Cliente VIP";
        } else if (subtotal >= 500) {
            return "Cliente Frecuente";
        } else {
            return "Cliente Estándar";
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        CarritoCompras carrito = new CarritoCompras();
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n=== PUNTO DE VENTA ===");
            System.out.println("1. Agregar producto");
            System.out.println("2. Ver resumen y pagar");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Precio del producto: $");
                    double precio = teclado.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad = teclado.nextInt();
                    carrito.agregarProducto(precio, cantidad);
                    break;

                case 2:
                    double totalFinal = carrito.calcularTotalConIVA();
                    int puntos = carrito.calcularPuntos();
                    String nivel = carrito.obtenerNivelCliente();

                    System.out.println("\n--- TICKET DE COMPRA ---");
                    System.out.println("Categoría: " + nivel);
                    System.out.println("Subtotal: $" + carrito.subtotal);
                    System.out.println("Total con IVA (16%): $" + totalFinal);
                    System.out.println("Puntos acumulados: " + puntos + " pts");

                    if (carrito.tieneEnvioGratis()) {
                        System.out.println("Envío: ¡GRATIS!");
                    } else {
                        System.out.println(
                                "Envío: $99.00 (te faltan $" + (500 - carrito.subtotal) + " para envío gratis)");
                    }
                    break;

                case 3:
                    System.out.println("Gracias por su compra.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        teclado.close();
    }
}