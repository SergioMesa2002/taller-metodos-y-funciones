import java.util.Scanner;

public class calculadora {
    Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al sistema de conversión");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.println("5. Potencia");
        System.out.println("6. Porcentaje");
        System.out.println("7. Raíz cuadrada");
        System.out.println("8. Salir");

        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                sumar();
                break;
            case 2:
                restar();
                break;
            case 3:
                multiplicar();
                break;
            case 4:
                dividir();
                break;
            case 5:
                potencianumero();
                break;
            case 6:
                porcentajenumero();
                break;
            case 7:
                raiznumero();
                break;
            case 8:
                System.out.println("¡Adiós!");
                break;
            default:
                System.out.println("Opción no válida.");
        }

        scanner.close();
    }

    public static void sumar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el primer número: ");
        int primernumero = scanner.nextInt();
        System.out.println("Digite el segundo número: ");
        int segundonumero = scanner.nextInt();
        int suma = primernumero + segundonumero;
        System.out.println("Suma: " + suma);
    }

    public static void restar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el primer número: ");
        int primernumero = scanner.nextInt();
        System.out.println("Digite el segundo número: ");
        int segundonumero = scanner.nextInt();
        int resta = primernumero - segundonumero;
        System.out.println("Resta: " + resta);
    }

    public static void multiplicar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el primer número: ");
        int primernumero = scanner.nextInt();
        System.out.println("Digite el segundo número: ");
        int segundonumero = scanner.nextInt();
        int multiplicacion = primernumero * segundonumero;
        System.out.println("Multiplicación: " + multiplicacion);
    }

    public static void dividir() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el primer número: ");
        int primernumero = scanner.nextInt();
        System.out.println("Digite el segundo número: ");
        int segundonumero = scanner.nextInt();

        if (segundonumero == 0) {
            System.out.println("Error: No se puede dividir por 0.");
        } else {
            double dividir = (double) primernumero / segundonumero;
            System.out.println("División: " + dividir);
        }
    }

    public static void potencianumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el número: ");
        int primernumero = scanner.nextInt();
        double potencia = Math.pow(primernumero, 2);
        System.out.println("Potencia (al cuadrado): " + potencia);
    }

    public static void porcentajenumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el número: ");
        int primernumero = scanner.nextInt();
        System.out.println("Porcentaje deseado: ");
        int segundonumero = scanner.nextInt();
        double porcentaje = primernumero * (segundonumero / 100.0);
        System.out.println("Porcentaje: " + porcentaje);
    }

    public static void raiznumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite el número: ");
        int primernumero = scanner.nextInt();
        double raizCuadrada = Math.sqrt(primernumero);
        System.out.println("Raíz cuadrada: " + raizCuadrada);
    }
}
