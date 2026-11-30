public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ejercicio 1: Datos personales ===");
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese su carrera: ");
        String carrera = scanner.nextLine();

        System.out.print("Ingrese su estatura en metros (ejemplo: 1.70): ");
        double estatura = Double.parseDouble(scanner.nextLine().replace(',', '.'));

        System.out.println("\n--- Datos ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");
    }
}