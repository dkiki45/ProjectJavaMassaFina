package model;

import java.io.Serializable;

/*
    Classe abstrata para uso nas classes filhas Restaurante e Supermecado
    Encapsulamento (protected) acessados apenas pelaa filhas do pacote
    Método abstrato (calcularDesconto): toda classe filha será OBRIGADA a 
    implementar sua própria regra de desconto. 
*/

public abstract class Cliente implements Serializable {
    protected String nome;
    protected String cnpj;
    protected String endereco;

    public Cliente(String nome, String cnpj, String endereco) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
    }

    public abstract double calcularDesconto(double valorTotalEntrega);

    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public String getEndereco() { return endereco; }
}