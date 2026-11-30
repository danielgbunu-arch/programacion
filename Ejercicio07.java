package ejercicios;

import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cantidadNumeros = 0;
        long sumaTotal = 0;
        int numero;

        System.out.println("=== Ejercicio 7: Suma hasta un número negativo ===");
        System.out.println("Ingrese números no negativos para sumar.");
        System.out.println("Escriba un número negativo para terminar.");

        while (true) {
            System.out.print("Ingrese un número: ");
            numero = scanner.nextInt();

            if (numero < 0) {
                break;
            }

            cantidadNumeros++;
            sumaTotal += numero;
        }

        System.out.println("Cantidad de números ingresados: " + cantidadNumeros);
        System.out.println("Suma total: " + sumaTotal);
    }
}
