package model;

public class Canelone extends Produto {
    public Canelone(double precoQuilograma) {
        super(precoQuilograma);
    }
    @Override
    public String getNomeFormato() { return "canelone"; }
    @Override
    public double getLimiteProducaoSemanal() { return 1600.0; } // limite
}