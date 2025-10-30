import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double PRECIO_ESCRITORIO = 650000;
        double descuento = 0;

        System.out.print("Ingrese la cantidad de escritorios comprados: ");
        int cantidad = sc.nextInt();

        double totalCompra = PRECIO_ESCRITORIO * cantidad;

        if (cantidad < 5) {
            descuento = 0.10; // 10%
        } else if (cantidad >= 5 && cantidad < 10) {
            descuento = 0.20; // 20%
        } else if (cantidad >= 10) {
            descuento = 0.40; // 40%
        }

        double valorDescuento = totalCompra * descuento;
        double totalPagar = totalCompra - valorDescuento;

        // Mostrar resultados
        System.out.println("\n----- FACTURA DE COMPRA -----");
        System.out.println("Cantidad de escritorios: " + cantidad);
        System.out.println("Valor unitario: $" + PRECIO_ESCRITORIO);
        System.out.println("Subtotal: $" + totalCompra);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Total a pagar: $" + totalPagar);

        sc.close();
    }
}
