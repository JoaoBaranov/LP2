package modelagem;

public class Paralelogramo implements Calculavel {
    private double base;
    private double altura;

    public Paralelogramo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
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
