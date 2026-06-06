package model;

public class Talharim extends Produto {
    public Talharim(double precoQuilograma) {
        super(precoQuilograma);
    }
    @Override
    public String getNomeFormato() { return "talharim"; }
    @Override
    public double getLimiteProducaoSemanal() { return 1000.0; } // limite
}