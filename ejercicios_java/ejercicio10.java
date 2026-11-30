package ejercicios;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long suma = 0;

        System.out.println("=== Ejercicio 10: Suma y promedio ===");

        for (int contador = 1; contador <= 10; contador++) {
            System.out.print("Ingrese el número entero " + contador + ": ");
            int numero = scanner.nextInt();
            suma += numero;
        }

        double promedio = suma / 10.0;
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}

