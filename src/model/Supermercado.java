package model;

// Herança de Cliente (extends)
public class Supermercado extends Cliente {

    public Supermercado(String nome, String cnpj, String endereco) {
        super(nome, cnpj, endereco);
    }

    @Override
    public double calcularDesconto(double valorTotalEntrega) {
        // Implementação do método abstrato: aplica 10% de desconto
        return valorTotalEntrega * 0.10;
    }
}