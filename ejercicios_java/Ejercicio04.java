package ejercicios;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ejercicio 4: Aprobación ===");
        System.out.print("Ingrese la nota del estudiante: ");
        double nota = Double.parseDouble(scanner.nextLine().replace(',', '.'));

        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }
}
