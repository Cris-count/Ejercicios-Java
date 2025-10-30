import java.util.Scanner;

public class Ejercicio8 {
    public static double calcularSubsidio(int estrato) {
        if (estrato == 1) {
            return 200000;
        } else if (estrato == 2) {
            return 100000;
        } else {
            return 0;
        }
    }

    public static double calcularDescuento(int estrato) {
        if (estrato == 1) {
            return 0.80;
        } else if (estrato == 2) {
            return 0.50;
        } else if (estrato == 3) {
            return 0.30;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double VALOR_CREDITO = 50000;
        double valorMatricula = 0;

        System.out.print("Ingrese el número de créditos: ");
        int creditos = sc.nextInt();

        System.out.print("Ingrese el estrato del estudiante (1 a 6): ");
        int estrato = sc.nextInt();

        if (creditos <= 20) {
            valorMatricula = creditos * VALOR_CREDITO;
        } else {
            int creditosExtra = creditos - 20;
            valorMatricula = (20 * VALOR_CREDITO) + (creditosExtra * (VALOR_CREDITO * 2));
        }

        double descuento = calcularDescuento(estrato);
        double valorConDescuento = valorMatricula * (1 - descuento);

        double subsidio = calcularSubsidio(estrato);

        System.out.println("\n----- INFORME DE MATRÍCULA -----");
        System.out.println("Créditos matriculados: " + creditos);
        System.out.println("Estrato: " + estrato);
        System.out.println("Valor total sin descuento: $" + valorMatricula);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Valor final de matrícula: $" + valorConDescuento);
        System.out.println("Subsidio de alimentación y transporte: $" + subsidio);

        sc.close();
    }
}
