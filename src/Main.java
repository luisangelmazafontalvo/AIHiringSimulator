import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("   AI HIRING SIMULATOR");
        System.out.println("====================================");

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = teclado.nextInt();

        System.out.print("Años de experiencia: ");
        int experiencia = teclado.nextInt();

        System.out.print("Nivel de ingles (1 - 10): ");
        int ingles = teclado.nextInt();

        System.out.print("Nivel de Java (1 - 10): ");
        int javaSkill = teclado.nextInt();

        int puntaje = 0;

        // Evaluación de edad
        if (edad >= 18) {
            puntaje += 10;
        }

        // Evaluación de experiencia
        puntaje += experiencia * 8;

        // Evaluación de inglés
        puntaje += ingles * 3;

        // Evaluación de Java
        puntaje += javaSkill * 4;

        // Límite máximo
        if (puntaje > 100) {
            puntaje = 100;
        }

        String nivel;
        String estado;
        String recomendacion;

        if (puntaje >= 80) {

            nivel = "Senior";
            estado = "APROBADO";
            recomendacion = "Excelente perfil para cargos de desarrollo.";

        } else if (puntaje >= 60) {

            nivel = "Semi Senior";
            estado = "APROBADO";
            recomendacion = "Buen perfil con potencial de crecimiento.";

        } else {

            nivel = "Junior";
            estado = "RECHAZADO";
            recomendacion = "Necesita fortalecer experiencia y conocimientos.";
        }

        System.out.println();
        System.out.println("====================================");
        System.out.println("      RESULTADO DEL ANALISIS");
        System.out.println("====================================");

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Experiencia: " + experiencia + " años");
        System.out.println("Nivel de ingles: " + ingles + "/10");
        System.out.println("Nivel de Java: " + javaSkill + "/10");

        System.out.println();
        System.out.println("Puntaje IA: " + puntaje + "%");
        System.out.println("Nivel detectado: " + nivel);
        System.out.println("Estado: " + estado);

        System.out.println();
        System.out.println("Recomendacion:");
        System.out.println(recomendacion);

        System.out.println();
        System.out.println("Analisis finalizado correctamente.");

        teclado.close();
    }
}