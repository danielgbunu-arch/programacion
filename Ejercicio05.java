package ejercicios;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ejercicio 5: Clasificación de notas ===");
        System.out.print("Ingrese una calificación entre 0 y 10: ");
        double calificacion = Double.parseDouble(scanner.nextLine().replace(',', '.'));

        if (calificacion < 0 || calificacion > 10) {
            System.out.println("Calificación fuera del rango permitido.");
        } else if (calificacion >= 9) {
            System.out.println("Excelente");
        } else if (calificacion >= 8) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7) {
            System.out.println("Bueno");
        } else if (calificacion >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
    }
}

