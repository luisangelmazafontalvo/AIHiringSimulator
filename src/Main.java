import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("AI Hiring Simulator");

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = teclado.nextInt();

        System.out.print("Años de experiencia: ");
        int experiencia = teclado.nextInt();

        System.out.print("Nivel de ingles (1-10): ");
        int ingles = teclado.nextInt();

        System.out.println();
        System.out.println("===== DATOS REGISTRADOS =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Experiencia: " + experiencia);
        System.out.println("Nivel de ingles: " + ingles);
    }
}