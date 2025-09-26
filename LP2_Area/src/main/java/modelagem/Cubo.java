package modelagem;

public class Cubo implements Calculavel {
    private double lado;

    public Cubo(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return 6 * lado * lado;
    }

    @Override
    public double calcularVolume() {
        return lado * lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 0;
    }
}
