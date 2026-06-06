package model;

public class Spaguetti extends Produto {
    public Spaguetti(double precoQuilograma) {
        super(precoQuilograma);
    }
    @Override
    public String getNomeFormato() { return "spaguetti"; }
    @Override
    public double getLimiteProducaoSemanal() { return 2000.0; } // limite
}