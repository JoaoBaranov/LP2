package modelagem;

public class FabricaFormasImpl implements FabricaFormas {

    @Override
    public Calculavel criar(String tipo, double... parametros) {

        String t = tipo.toLowerCase();

        switch (t) {
            case "retangulo":
                if (parametros.length >= 2) {
                    return new Retangulo(parametros[0], parametros[1]);
                }
                break;

            case "paralelogramo":
                if (parametros.length >= 2) {
                    return new Paralelogramo(parametros[0], parametros[1]);
                }
                break;

            case "circunferencia":
                if (parametros.length >= 1) {
                    return new Circunferencia(parametros[0]);
                }
                break;

            case "cubo":
                if (parametros.length >= 1) {
                    return new Cubo(parametros[0]);
                }
                break;

            case "losango":
                if (parametros.length >= 2) {
                    return new Losango(parametros[0], parametros[1]);
                }
                break;

            case "hexagono":
                if (parametros.length >= 1) {
                    return new Hexagono(parametros[0]);
                }
                break;
        }


        throw new IllegalArgumentException("Tipo ou parâmetros inválidos para criar a forma: " + tipo);
    }
}
