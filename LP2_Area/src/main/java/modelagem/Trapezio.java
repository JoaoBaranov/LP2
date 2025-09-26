package modelagem;

public class Trapezio implements Calculavel {
    private double baseMaior;
    private double baseMenor;
    private double altura;

    public Trapezio(double baseMaior, double baseMenor, double altura) {
        this.baseMaior = baseMaior;
        this.baseMenor = baseMenor;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return ((baseMaior + baseMenor) * altura) / 2.0;
    }

    @Override
    public double calcularVolume() {
        return 0;
    }

    @Override
    public double calcularPerimetro() {

        return baseMaior + baseMenor + 2 * altura;
    }

    @Override
    public String toString() {
        return "Trapézio [baseMaior=" + baseMaior + ", baseMenor=" + baseMenor + ", altura=" + altura + "]";
    }
}
