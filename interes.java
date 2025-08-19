import java.util.Scanner;

public class interes {

    // Método para calcular e imprimir los intereses
    public static void intereses(double saldo) {
        double calculo = saldo + saldo * 0.15;
        System.out.println("El saldo con intereses es: " + calculo); // Imprimir directamente el cálculo
    }

    public static void main(String[] args) {
        // Crear un objeto Scanner para leer datos del usuario
        Scanner scanner = new Scanner(System.in);

        // Variable para el saldo
        double saldo;



        // Solicitar saldo al usuario
        System.out.print("Ingresa el saldo: ");
        saldo = scanner.nextDouble();  // Leer el saldo como un número decimal

        // Mostrar el saldo ingresado
        System.out.println("El saldo ingresado es: " + saldo);

        // Calcular y mostrar los intereses utilizando el método 'intereses'
        intereses(saldo); // Llamada al método que ya imprime el saldo con intereses

        // Cerrar el scanner
        scanner.close();
    }
}
