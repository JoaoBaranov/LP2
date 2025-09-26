package modelagem;

public class Triangulo implements Calculavel {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }

    @Override
    public double calcularVolume() {
        return 0;
    }

    @Override
    public double calcularPerimetro() {

        return base * 3;
    }

    @Override
    public String toString() {
        return "Triângulo [base=" + base + ", altura=" + altura + "]";
    }
}
