package punto1;


public class NotaControlador {
    private NotaModelo modelo;
    private NotaVista vista;

    public NotaControlador(NotaModelo modelo, NotaVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void ejecutar() {
        // Le pide la nota a la vista
        int nota = vista.leerNota();
        // Se la pasa al modelo
        modelo.setNotaNumerica(nota);
        // Obtiene el resultado del modelo
        String texto = modelo.convertirAFormaTexto();
        // Le dice a la vista que lo muestre
        vista.mostrarResultado(texto);
    }
}