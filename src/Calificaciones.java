import java.util.Scanner;

public class Calificaciones {

    // --- Atributos de la clase ---
    String nombreEstudiante;
    double[] calificaciones = new double[5];

    // --- Métodos de la clase ---
    public double calcularPromedio(double[] calificaciones) {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        return suma / calificaciones.length;
    }


    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    public void imprimirResultados(String nombre, double[] calificaciones, double promedio, char calificacionLetra) {
        System.out.println("Nombre del estudiante: " + nombre);
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacionLetra);
    }

    // --- Método principal para ejecutar el programa ---
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Calificaciones alumno = new Calificaciones();
        System.out.print("Introduce el nombre del estudiante: ");
        alumno.nombreEstudiante = scanner.nextLine();

        for (int i = 0; i < alumno.calificaciones.length; i++) {
            System.out.print("Introduce la calificación " + (i + 1) + ": ");
            alumno.calificaciones[i] = scanner.nextDouble();
        }

        scanner.close();

        double promedioFinal = alumno.calcularPromedio(alumno.calificaciones);
        char calificacionLetraFinal = alumno.obtenerCalificacionFinal(promedioFinal);

        System.out.println("\n--- Resultados ---");
        alumno.imprimirResultados(alumno.nombreEstudiante, alumno.calificaciones, promedioFinal, calificacionLetraFinal);
    }
}
