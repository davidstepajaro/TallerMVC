package punto2;
import java.util.Scanner;

public class FechaVista {
    private Scanner sc = new Scanner(System.in);

    public int[] leerFecha(String mensaje) {
        System.out.println("--- " + mensaje + " ---");
        System.out.print("Dia: "); int d = sc.nextInt();
        System.out.print("Mes: "); int m = sc.nextInt();
        System.out.print("Anio: "); int a = sc.nextInt();
        return new int[]{d, m, a};
    }

    public void mostrarResultado(int dias) {
        System.out.println("La diferencia es de: " + dias + " dias.");
    }
}