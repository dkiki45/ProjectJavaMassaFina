package model;

// Herança de Cliente (extends)
public class Restaurante extends Cliente {

    public Restaurante(String nome, String cnpj, String endereco) {
        super(nome, cnpj, endereco);
    }

    @Override
    public double calcularDesconto(double valorTotalEntrega) {
        // Restaurantes não recebem desconto na entrega
        return 0.0;
    }
}