package punto2;

public class FechaControlador {
    private FechaModelo modelo;
    private FechaVista vista;

    public FechaControlador(FechaModelo m, FechaVista v) {
        this.modelo = m;
        this.vista = v;
    }

    public void ejecutar() { 
        int[] f1 = vista.leerFecha("Fecha 1");
        int[] f2 = vista.leerFecha("Fecha 2");
        modelo.setFechas(f1[0], f1[1], f1[2], f2[0], f2[1], f2[2]);
        vista.mostrarResultado(modelo.obtenerDiferencia());
    }
}