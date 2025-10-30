import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresar el primer numero: ");
        int num1 = sc.nextInt();

        System.out.println("Ingresar el segundo numero: ");
        int num2 = sc.nextInt();

        System.out.println("Ingresar el tercer numero: ");
        int num3 = sc.nextInt();

        if(num1 > num2 && num1 > num3 && num2 > num3) {
            System.out.println("El mayor es: " + num1);
            System.out.println("El del medio es: " + num2);
            System.out.println("El menor es: " + num3);
        } else if(num1 > num2 && num1 > num3 && num3 > num2) {
            System.out.println("El mayor es: " + num1);
            System.out.println("El del medio es: " + num3);
            System.out.println("El menor es: " + num2);
        } else if(num2 > num1 && num2 > num3 && num1 > num3) {
            System.out.println("El mayor es: " + num2);
            System.out.println("El del medio es: " + num1);
            System.out.println("El menor es: " + num3);
        } else if(num2 > num1 && num2 > num3 && num3 > num1) {
            System.out.println("El mayor es: " + num2);
            System.out.println("El del medio es: " + num3);
            System.out.println("El menor es: " + num1);
        } else if(num3 > num1 && num3 > num2 && num1 > num2) {
            System.out.println("El mayor es: " + num3);
            System.out.println("El del medio es: " + num1);
            System.out.println("El menor es: " + num2);
        } else {
            System.out.println("El mayor es: " + num3);
            System.out.println("El del medio es: " + num2);
            System.out.println("El menor es: " + num1);

        }
    }
}
