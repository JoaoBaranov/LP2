package modelagem;

public class Retangulo implements Calculavel {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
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
