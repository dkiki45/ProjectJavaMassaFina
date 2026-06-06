package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Entrega implements Serializable {
    // Ao invés de criar variáveis soltas para Nome, CNPJ e Endereço, 
    // nós encapsulamos o objeto Cliente inteiro aqui dentro.
    private Cliente cliente;
    private List<ItemEntrega> itens;

    public Entrega(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemEntrega item) {
        this.itens.add(item);
    }

    public double calcularValorTotalBruto() {
        double total = 0.0;
        // extrai cada item da lista sem precisar do contador
        for (ItemEntrega item : itens) {
            total += item.getValorItem(); // Acumula o valor de cada item na variável total
        }
        
        return total;
    }

    public double calcularValorFinalComDesconto() {
        double totalBruto = calcularValorTotalBruto();
        // Polimorfismo, a propria classe resolve o desconto em tempo de execucao.
        double desconto = cliente.calcularDesconto(totalBruto); 
        
        return totalBruto - desconto;
    }

    public Cliente getCliente() { return cliente; }
    public List<ItemEntrega> getItens() { return itens; }
}