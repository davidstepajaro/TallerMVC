package punto3;

public class LetrasModelo {
    private int nota;
    private String[] nombres = {"cero", "uno", "dos", "tres", "cuatro", "cinco", 
                                "seis", "siete", "ocho", "nueve", "diez"};

    public void setNota(int nota) { this.nota = nota; }

    public String convertirALetras() {
        if (nota >= 0 && nota <= 10) return nombres[nota];
        return "Nota inválida";
    }
}