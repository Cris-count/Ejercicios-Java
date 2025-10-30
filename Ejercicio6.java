import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el salario básico por hora: ");
        double salarioHora = sc.nextDouble();

        System.out.print("Ingrese el número de horas trabajadas en el mes: ");
        double horasTrabajadas = sc.nextDouble();

        double salarioMensual = salarioHora * horasTrabajadas;

        double salarioMinimo = 1300000;

        if (salarioMensual > salarioMinimo) {
            System.out.println("Empleado: " + nombre);
            System.out.println("Salario mensual: $" + salarioMensual);
        } else {
            System.out.println("Empleado: " + nombre);
        }

        sc.close();
    }
}
