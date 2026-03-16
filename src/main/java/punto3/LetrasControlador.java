package punto3;

public class LetrasControlador {
    private LetrasModelo modelo;
    private LetrasVista vista;

    public LetrasControlador(LetrasModelo m, LetrasVista v) {
        this.modelo = m;
        this.vista = v;
    }

    public void ejecutar() {
        int n = vista.leerNota();
        modelo.setNota(n);
        vista.mostrar(modelo.convertirALetras());
    }
}