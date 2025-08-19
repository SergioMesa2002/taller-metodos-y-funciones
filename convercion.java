import java.util.Scanner;


public class convercion {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("bienvenido al sistema de conversion");
        System.out.println("1. conversion a centimetros");
        System.out.println("2. kilos a libras ");
        System.out.println("3.conversion celcius a farenheit");

        int opcion = scanner.nextInt();;
     switch (opcion) {
         case 1:
            calcularCentimetros();

         case 2:
             calcularkilogramos();



             case 3:

                 calculartempearatura();




     }



    }

    public static void calcularCentimetros() {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("digite los kilometros");
        int kilometros = scanner.nextInt();
        int centimetros = kilometros * 100000;
        System.out.println(kilometros + " kilómetros son " + centimetros + " centímetros.");
    }

    public static void calcularkilogramos() {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("digite los kilogramos");
        int kilogramos = scanner.nextInt();
        int libras = kilogramos * 2;
        System.out.println(kilogramos + " kilógramos son " + libras + " libras");
    }

    public static void calculartempearatura() {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("digite la temperatura en celsius");
        int celsius = scanner.nextInt();
        int  farenheit = (celsius * 9 )+32;
        System.out.println( celsius + " celsisus son " + farenheit + " farenheit.");
    }



}
