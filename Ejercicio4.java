import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el primer numero: ");
        int a = sc.nextInt();

        System.out.println("Ingresa el segundo numero: ");
        int b = sc.nextInt();

        int op1 = a % b;
        int op2 = b % a;

        if(op1 == 0){
            System.out.println("El numero " +a+ " es multiplo de " +b);
        }else if(op2 == 0){
            System.out.println("El numero " +b+ " es multiplo de " +a);
        }else if(op1 != 0){
            System.out.println("El numero " +a+ " no es multiplo de " +b);
        }else{
            System.out.println("El numero " +b+ " no es multiplo de " +a);
        }
    }
}
