import java.util.Scanner;
import punto1.*;
import punto2.*;
import punto3.*;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ DEL TALLER MVC ---");
            System.out.println("1. Ejercicio 1 (Notas: Insuficiente, Bien...)");
            System.out.println("2. Ejercicio 2 (Diferencia de Fechas)");
            System.out.println("3. Ejercicio 3 (Nota en Letras: cero, uno...)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    // Ejecuta el punto 1
                    new NotaControlador(new NotaModelo(), new NotaVista()).ejecutar();
                    break;
                case 2:
                    // Ejecuta el punto 2
                    new FechaControlador(new FechaModelo(), new FechaVista()).ejecutar();
                    break;
                case 3:
                    // Ejecuta el punto 3
                    new LetrasControlador(new LetrasModelo(), new LetrasVista()).ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}