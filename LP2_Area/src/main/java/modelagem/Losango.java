package modelagem;

public class Losango implements Calculavel {
    private double d1;
    private double d2;

    public Losango(double d1, double d2) {
        this.d1 = d1;
        this.d2 = d2;
    }

    @Override
    public double calcularArea() {
        return (d1 * d2) / 2;
    }

    @Override
    public double calcularVolume() {
        return 0;
    }

    @Override
    public double calcularPerimetro() {
        return 0;
    }
}
