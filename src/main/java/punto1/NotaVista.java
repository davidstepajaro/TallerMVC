package punto1;


import java.util.Scanner;

public class NotaVista {
    private Scanner entrada = new Scanner(System.in);

    public int leerNota() {
        System.out.println("Por favor, ingrese una nota de 0 a 10:");
        return entrada.nextInt();
    }

    public void mostrarResultado(String resultado) {
        System.out.println("El resultado es: " + resultado);
    }
}