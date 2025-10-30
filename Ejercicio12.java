import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos números desea: ");
        int n = sc.nextInt();

        int suma = 0;
        int contador = 0;

        for (int i = 1; i <= n; i++) {
            System.out.printf("%4d", i);
            suma += i;
            contador++;

            if (contador % 15 == 0) {
                System.out.println();
            }
        }

        double promedio = (double) suma / n;

        System.out.println("\n\nLa suma es: " + suma);
        System.out.println("El promedio es: " + (int) promedio);

        sc.close();
    }
}
