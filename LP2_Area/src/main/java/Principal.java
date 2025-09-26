import modelagem.Calculavel;
import modelagem.Circunferencia;
import modelagem.FabricaFormas;
import modelagem.FabricaFormasImpl;
import modelagem.Retangulo;
import modelagem.TipoForma;

public class Principal {
    public static void main(String[] args) {
        FabricaFormas fabrica = new FabricaFormasImpl();
        System.out.println("--- Teste de Fábrica de Formas e Cálculos ---");

        Calculavel retangulo = fabrica.criar(TipoForma.Retangulo.name(), 10.0, 5.0);

        Calculavel circunferencia = fabrica.criar(TipoForma.Circunferencia.name(), 3.0);

        Calculavel cubo = fabrica.criar(TipoForma.Cubo.name(), 4.0);

        Calculavel losango = fabrica.criar(TipoForma.Losango.name(), 8.0, 6.0);

        Calculavel triangulo = fabrica.criar(TipoForma.Triangulo.name(), 10.0, 7.0);

        Calculavel trapezio = fabrica.criar(TipoForma.Trapezio.name(), 12.0, 8.0, 5.0);


        Calculavel[] formas = {retangulo, circunferencia, cubo, losango, triangulo, trapezio};

        for (Calculavel forma : formas) {
            System.out.println("\n----------------------------------------------------");

            String nomeForma = forma.getClass().getSimpleName();

            if (forma instanceof Retangulo) {
                System.out.println("Forma: Retângulo (10.0 x 5.0)");
            } else if (forma instanceof Circunferencia) {
                System.out.println("Forma: Circunferência (raio 3.0)");
            } else {
                System.out.println("Forma: " + nomeForma);
            }

            System.out.printf("  Área: %.2f\n", forma.calcularArea());
            System.out.printf("  Perímetro: %.2f\n", forma.calcularPerimetro());

            if (forma.calcularVolume() > 0) {
                System.out.printf("  Volume: %.2f\n", forma.calcularVolume());
            } else if (forma.calcularVolume() == 0) {
                System.out.println("  Volume: N/A (Forma plana)");
            }

        }

        try {
            System.out.println("\n----------------------------------------------------");
            System.out.println("Tentando criar forma inválida (Esfera):");
            fabrica.criar("Esfera", 5.0);
        } catch (IllegalArgumentException e) {
            System.err.println("  ERRO: " + e.getMessage());
        }
        System.out.println("----------------------------------------------------");
    }
}