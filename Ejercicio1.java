import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Ingresa un numero: ");
        int n = in.nextInt();

        int comprovar = n % 2;

        String resulta = comprovar == 0 ? "es par" : "es impar";

        System.out.println(resulta);

    }
}