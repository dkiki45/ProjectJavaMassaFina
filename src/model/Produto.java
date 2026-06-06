package model;

import java.io.Serializable;

/*
    classe abstrata para centralizar precoQuilograma
*/
public abstract class Produto implements Serializable {
    protected double precoQuilograma;

    public Produto(double precoQuilograma) {
        this.precoQuilograma = precoQuilograma;
    }

    public double getPrecoQuilograma() {
        return precoQuilograma;
    }

    // Métodos abstratos que obrigam as subclasses a informarem suas regras
    public abstract String getNomeFormato();
    public abstract double getLimiteProducaoSemanal();
}