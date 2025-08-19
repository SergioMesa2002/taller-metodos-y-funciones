import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ingrese nombre del estudiante (apellido, nombre): ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Ingrese calificacion 1: ");
        double cal1 = sc.nextDouble();

        System.out.print("Ingrese calificacion 2: ");
        double cal2 = sc.nextDouble();

        System.out.print("Ingrese calificacion 3: ");
        double cal3 = sc.nextDouble();

        double promedio = (cal1 + cal2 + cal3) / 3;

        String letra;
        if (promedio >= 90) {
            letra = "A";
        } else if (promedio >= 80) {
            letra = "B";
        } else if (promedio >= 70) {
            letra = "C";
        } else if (promedio >= 60) {
            letra = "D";
        } else {
            letra = "F";
        }

        String estado = (promedio >= 70) ? "APROBADO" : "REPROBADO";

        System.out.println("=== REPORTE DE ESTUDIANTE ===");
        System.out.println("estudiante: " + nombre);
        System.out.println("Usuario: " + usuario);
        System.out.printf("Calificaciones: %.1f, %.1f, %.1f%n", cal1, cal2, cal3);
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println("Calificación: " + letra);
        System.out.println("Estado: " + estado);

        sc.close();
    }
}