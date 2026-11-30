package ejercicios;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double numeroMayor = 0;
        double numeroMenor = 0;

        System.out.println("=== Ejercicio 11: Número mayor y menor ===");

        for (int contador = 1; contador <= 10; contador++) {
            System.out.print("Ingrese el número " + contador + ": ");
            double numero = Double.parseDouble(scanner.nextLine().replace(',', '.'));

            if (contador == 1) {
                numeroMayor = numero;
                numeroMenor = numero;
            } else {
                if (numero > numeroMayor) {
                    numeroMayor = numero;
                }
                if (numero < numeroMenor) {
                    numeroMenor = numero;
                }
            }
        }

        System.out.println("Número mayor: " + numeroMayor);
        System.out.println("Número menor: " + numeroMenor);
    }
}

