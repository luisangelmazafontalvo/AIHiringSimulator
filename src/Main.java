import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("AI Hiring Simulator");

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();

        System.out.println("Bienvenido " + nombre);

    }
}