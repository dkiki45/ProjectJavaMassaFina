package model;

import java.io.Serializable;

/*
    Classe auxiliar para organizar lista de itens dentro de Entrega
*/

public class ItemEntrega implements Serializable {
    private int numeroPedido;
    private String formaMacarrao;
    private double quantidadeKg;
    private double precoQuilograma;

    public ItemEntrega(int numeroPedido, String formaMacarrao, double quantidadeKg, double precoQuilograma) {
        this.numeroPedido = numeroPedido;
        this.formaMacarrao = formaMacarrao;
        this.quantidadeKg = quantidadeKg;
        this.precoQuilograma = precoQuilograma;
    }

    public double getValorItem() {
        return quantidadeKg * precoQuilograma;
    }

    // Getters
    public int getNumeroPedido() { return numeroPedido; }
    public String getFormaMacarrao() { return formaMacarrao; }
    public double getQuantidadeKg() { return quantidadeKg; }
    public double getPrecoQuilograma() { return precoQuilograma; }
}