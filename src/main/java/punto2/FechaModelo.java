package punto2;

public class FechaModelo {
    private int d1, m1, a1, d2, m2, a2;

    public void setFechas(int d1, int m1, int a1, int d2, int m2, int a2) {
        this.d1 = d1; this.m1 = m1; this.a1 = a1;
        this.d2 = d2; this.m2 = m2; this.a2 = a2;
    }

    public int obtenerDiferencia() {
        int total1 = (a1 * 360) + (m1 * 30) + d1;
        int total2 = (a2 * 360) + (m2 * 30) + d2;
        return Math.abs(total2 - total1);
    }
}