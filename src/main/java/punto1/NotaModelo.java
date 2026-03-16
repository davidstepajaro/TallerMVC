package punto1;



public class NotaModelo {
    // 1. Atributos 
    private int notaNumerica;

    // 2. Constructor
    public NotaModelo() {}

    // 3. Getters y Setters
    public int getNotaNumerica() {
        return notaNumerica;
    }

    public void setNotaNumerica(int notaNumerica) {
        this.notaNumerica = notaNumerica;
    }

    // 4. Método de lógica
    public String convertirAFormaTexto() {
        if (notaNumerica < 5) return "Insuficiente";
        if (notaNumerica < 7) return "Suficiente";
        if (notaNumerica < 9) return "Bien";
        return "Excelente";
    }
}