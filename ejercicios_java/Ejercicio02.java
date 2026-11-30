package ejercicios;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ejercicio 2: Operaciones aritméticas ===");
        System.out.print("Ingrese el primer número entero: ");
        int primerNumero = scanner.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        int segundoNumero = scanner.nextInt();

        int suma = primerNumero + segundoNumero;
        int resta = primerNumero - segundoNumero;
        int multiplicacion = primerNumero * segundoNumero;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        if (segundoNumero != 0) {
            double division = (double) primerNumero / segundoNumero;
            int residuo = primerNumero % segundoNumero;
            System.out.println("División: " + division);
            System.out.println("Residuo: " + residuo);
        } else {
            System.out.println("División: no es posible dividir entre cero.");
            System.out.println("Residuo: no se puede calcular con divisor cero.");
        }
    }
}
