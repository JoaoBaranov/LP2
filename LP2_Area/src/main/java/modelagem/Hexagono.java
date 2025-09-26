package modelagem;

public class Hexagono implements Calculavel {
    private double lado;

    public Hexagono(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return (3 * Math.sqrt(3) * lado * lado) / 2;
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
