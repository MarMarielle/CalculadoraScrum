package calculadora;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        int opcion;
        double num1, num2, resultado;

        System.out.println("CALCULADORA");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");

        System.out.print("Seleccione una opcion: ");
        opcion = scanner.nextInt();

        System.out.print("Ingrese el primer numero: ");
        num1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        num2 = scanner.nextDouble();

        switch(opcion) {

            case 1:
                resultado = calc.sumar(num1, num2);
                System.out.println("Resultado: " + resultado);
                break;

            case 2:
                resultado = calc.restar(num1, num2);
                System.out.println("Resultado: " + resultado);
                break;

            case 3:
                resultado = calc.multiplicar(num1, num2);
                System.out.println("Resultado: " + resultado);
                break;

            case 4:
                resultado = calc.dividir(num1, num2);
                System.out.println("Resultado: " + resultado);
                break;

            default:
                System.out.println("Opcion invalida");
        }

        scanner.close();
    }
}