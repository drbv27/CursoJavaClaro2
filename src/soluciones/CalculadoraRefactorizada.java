package soluciones;

import java.util.Scanner;

public class CalculadoraRefactorizada {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce el primer número:");
        double num1 = lector.nextDouble();

        System.out.println("Introduce el segundo número:");
        double num2 = lector.nextDouble();

        // Llamamos a cada método y mostramos su resultado
        System.out.println("Suma: " + sumar(num1, num2));
        System.out.println("Resta: " + restar(num1, num2));
        System.out.println("Multiplicación: " + multiplicar(num1, num2));

        if (num2 != 0) {
            System.out.println("División: " + dividir(num1, num2));
        } else {
            System.out.println("División: No se puede dividir por cero.");
        }
    }

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }
}