package model;

import java.io.Serializable;

public class Pedido implements Serializable, Processavel {
    private int numero;
    private String cnpjCliente;
    private String formaMacarrao;
    private double quantidadeKg;
    private int semanaOrigem;

    // AQUI: Usamos a cláusula 'throws' para repassar a responsabilidade de tratar o erro para o P1.
    public Pedido(int numero, String cnpjCliente, String formaMacarrao, double quantidadeKg, int semanaOrigem) 
            throws TipoMacarraoInvalidoException, QuantidadeInvalidaException {
        
        // Validação da regra de negócio: Quantidade não pode ser zero ou negativa
        if (quantidadeKg <= 0) {
            throw new QuantidadeInvalidaException("Erro no Pedido " + numero + ": A quantidade deve ser maior que zero.");
        }
        
        // Validação da regra de negócio: A fábrica só produz spaguetti, canelone ou talharim
        if (!formaMacarrao.equalsIgnoreCase("spaguetti") && 
            !formaMacarrao.equalsIgnoreCase("canelone") && 
            !formaMacarrao.equalsIgnoreCase("talharim")) {
            throw new TipoMacarraoInvalidoException("Erro no Pedido " + numero + ": Formato '" + formaMacarrao + "' é inválido.");
        }

        this.numero = numero;
        this.cnpjCliente = cnpjCliente;
        this.formaMacarrao = formaMacarrao;
        this.quantidadeKg = quantidadeKg;
        this.semanaOrigem = semanaOrigem;
    }

    public int getNumero() { return numero; }
    public String getCnpjCliente() { return cnpjCliente; }
    public String getFormaMacarrao() { return formaMacarrao; }
    public double getQuantidadeKg() { return quantidadeKg; }
    public int getSemanaOrigem() { return semanaOrigem; }
    
    @Override
    public String toString() {
        return "Pedido nº " + numero + " | Cliente: " + cnpjCliente + " | " + quantidadeKg + "kg de " + formaMacarrao;
    }
    @Override
    public String gerarLog() {
        return "Semana " + semanaOrigem + " | Pedido " + numero + " processado.";
    }
}