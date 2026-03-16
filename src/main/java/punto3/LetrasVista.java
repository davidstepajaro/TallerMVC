package punto3;
import java.util.Scanner;

public class LetrasVista {
    private Scanner sc = new Scanner(System.in);

    public int leerNota() {
        System.out.print("Ingrese nota (0-10): ");
        return sc.nextInt();
    }

    // Cambia el nombre a mostrar (como pide el controlador)
    public void mostrar(String texto) {
        System.out.println("Resultado: " + texto);
    }
}