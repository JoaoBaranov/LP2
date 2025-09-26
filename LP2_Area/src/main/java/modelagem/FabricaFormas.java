package modelagem;

public interface FabricaFormas {

    Calculavel criar(String tipo, double... parametros);
}
