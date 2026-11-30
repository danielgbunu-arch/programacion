package ejercicios;

import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ejercicio 9: Tabla de multiplicar ===");
        System.out.print("Ingrese un número entero: ");
        int numero = scanner.nextInt();

        for (int multiplicador = 1; multiplicador <= 12; multiplicador++) {
            int resultado = numero * multiplicador;
            System.out.println(numero + " x " + multiplicador + " = " + resultado);
        }
    }
}
