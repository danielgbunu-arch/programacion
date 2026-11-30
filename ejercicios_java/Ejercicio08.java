package ejercicios;

import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String contrasenaIngresada;
        String contrasenaCorrecta = "java2026";

        System.out.println("=== Ejercicio 8: Validación de contraseña ===");

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasenaIngresada = scanner.nextLine();

            if (!contrasenaIngresada.equals(contrasenaCorrecta)) {
                System.out.println("Contraseña incorrecta. Inténtelo de nuevo.");
            }
        } while (!contrasenaIngresada.equals(contrasenaCorrecta));

        System.out.println("Acceso concedido.");
    }
}

