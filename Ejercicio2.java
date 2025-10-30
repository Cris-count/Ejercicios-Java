import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Ingrese el primer numero: ");
        int a = in.nextInt();

        System.out.println("Ingrese el segundo numero: ");
        int b = in.nextInt();

        System.out.println("Ingrese el tercer numero: ");
        int c = in.nextInt();


        if(a >= b && a >= c){
            System.out.println(a + " es el mayor");
        } else if(b >= a && b >= c){
            System.out.println(b + " es el mayor");
        } else {
            System.out.println(c + " es el mayor");
        }
    }
}
