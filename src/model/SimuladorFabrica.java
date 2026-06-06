package model;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap; 
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe responsável por ser o "Motor" da fábrica.
 * Executa as regras de negócio, controla limites de produção e gera os relatórios.
 */
public class SimuladorFabrica {

    // Constantes de limite máximo de produção estipuladas nos requisitos
    private static final double MAX_SPAGUETTI = 2000.0;
    private static final double MAX_CANELONE = 1600.0;
    private static final double MAX_TALHARIM = 1000.0;

    // Listas para separar o fluxo de sucesso e o fluxo de erro
    private List<Pedido> pedidosAprovados = new ArrayList<>();
    private List<Pedido> pedidosCancelados = new ArrayList<>();

    /**
     * Filtra os pedidos da semana e verifica se a fábrica tem capacidade para produzi-los.
     */
    public void processarPedidosDaSemana(int semana, List<Pedido> todosOsPedidos) {
        double totalSpaguetti = 0;
        double totalCanelone = 0;
        double totalTalharim = 0;

        // Itera sobre todos os pedidos em memória
        for (Pedido p : todosOsPedidos) {
            // Separa apenas os pedidos correspondentes à semana que estamos simulando
            if (p.getSemanaOrigem() == semana) {
                try {
                    // Verificação de limites e lançamento da exceção customizada (throw)
                    if (p.getFormaMacarrao().equalsIgnoreCase("spaguetti")) {
                        if (totalSpaguetti + p.getQuantidadeKg() > MAX_SPAGUETTI) {
                            throw new CapacidadeExcedidaException("Spaguetti excedeu o limite de " + MAX_SPAGUETTI + "kg.");
                        }
                        totalSpaguetti += p.getQuantidadeKg();
                    } 
                    else if (p.getFormaMacarrao().equalsIgnoreCase("canelone")) {
                        if (totalCanelone + p.getQuantidadeKg() > MAX_CANELONE) {
                            throw new CapacidadeExcedidaException("Canelone excedeu o limite de " + MAX_CANELONE + "kg.");
                        }
                        totalCanelone += p.getQuantidadeKg();
                    } 
                    else if (p.getFormaMacarrao().equalsIgnoreCase("talharim")) {
                        if (totalTalharim + p.getQuantidadeKg() > MAX_TALHARIM) {
                            throw new CapacidadeExcedidaException("Talharim excedeu o limite de " + MAX_TALHARIM + "kg.");
                        }
                        totalTalharim += p.getQuantidadeKg();
                    }

                    // Se passou pelos limites sem estourar a exceção, aprova o pedido
                    pedidosAprovados.add(p);
                } catch (CapacidadeExcedidaException e) {
                    // Captura a exceção e isola o pedido reprovado
                    pedidosCancelados.add(p);
                }
            }
        }
    }

    /**
     * Exporta os pedidos que estouraram o limite para um CSV.
     */
    public void exportarPedidosCanceladosCSV() {
        if (pedidosCancelados.isEmpty()) return;
        String caminhoArquivo = "dados/saidas/pedidos_cancelados.csv";
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(caminhoArquivo))) {
            writer.println("Semana;NumeroPedido;CNPJ;Formato;QuantidadeKg;Status");
            for (Pedido p : pedidosCancelados) {
                writer.println(p.getSemanaOrigem() + ";" + p.getNumero() + ";" + p.getCnpjCliente() + ";" + 
                               p.getFormaMacarrao() + ";" + p.getQuantidadeKg() + ";CANCELADO_CAPACIDADE_EXCEDIDA");
            }
        } catch (java.io.IOException e) {}
    }

    /**
     * Exporta a programação de fabricação, jogando a data para a semana seguinte (Semana + 1).
     */
    public void exportarProgramacaoFabricacaoCSV() {
        if (pedidosAprovados.isEmpty()) return;
        String caminhoArquivo = "dados/saidas/programacao_fabricacao.csv";
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(caminhoArquivo))) {
            writer.println("SemanaFabricacao;NumeroPedido;FormatoMacarrao;QuantidadeKgAprovada");
            for (Pedido p : pedidosAprovados) {
                int semanaFabricacao = p.getSemanaOrigem() + 1; 
                writer.println(semanaFabricacao + ";" + p.getNumero() + ";" + p.getFormaMacarrao() + ";" + p.getQuantidadeKg());
            }
        } catch (java.io.IOException e) {}
    }

    /**
     * Agrupa os pedidos por cliente usando Map, aplica polimorfismo de desconto e agenda para a Semana + 2.
     */
    public void exportarProgramacaoEntregasCSV() {
        if (pedidosAprovados.isEmpty()) return;
        // Estrutura de dicionário para garantir apenas UMA entrega por CNPJ
        Map<String, Entrega> entregasPorCliente = new HashMap<>();

        for (Pedido p : pedidosAprovados) {
            String cnpj = p.getCnpjCliente();
            if (!entregasPorCliente.containsKey(cnpj)) {
                Cliente cliente;
                // Instanciação baseada em regras (finais específicos indicam Supermercados)
                if (cnpj.endsWith("11") || cnpj.endsWith("22") || cnpj.endsWith("33")) {
                    cliente = new Supermercado("Supermercado " + cnpj, cnpj, "Sede");
                } else {
                    cliente = new Restaurante("Restaurante " + cnpj, cnpj, "Sede");
                }
                entregasPorCliente.put(cnpj, new Entrega(cliente));
            }
            Entrega entrega = entregasPorCliente.get(cnpj);
            
            // Definição de preço por quilo baseada no tipo de macarrão
            double precoKg = p.getFormaMacarrao().equalsIgnoreCase("spaguetti") ? 5.0 : 
                             (p.getFormaMacarrao().equalsIgnoreCase("canelone") ? 7.0 : 6.0);
            entrega.adicionarItem(new ItemEntrega(p.getNumero(), p.getFormaMacarrao(), p.getQuantidadeKg(), precoKg));
        }

        String caminhoArquivo = "dados/saidas/programacao_entregas.csv";
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(caminhoArquivo))) {
            writer.println("SemanaEntrega;CNPJ;ValorTotalFaturado");
            for (Map.Entry<String, Entrega> conjunto : entregasPorCliente.entrySet()) {
                int semanaEntrega = pedidosAprovados.get(0).getSemanaOrigem() + 2;
                
                // Chamada polimórfica: o objeto decide sozinho se tem desconto de 10% ou não
                double valorFinal = conjunto.getValue().calcularValorFinalComDesconto();
                writer.println(semanaEntrega + ";" + conjunto.getKey() + ";" + String.format("%.2f", valorFinal));
            }
        } catch (java.io.IOException e) {}
    }

    /**
     * Gera o arquivo .txt registrando o instante de tempo (timestamp) de cada evento.
     */
    public void exportarLogComTimestamp(int semana) {
        String caminhoArquivo = "dados/saidas/log_eventos_semana_" + semana + ".txt";
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(caminhoArquivo))) {
            writer.println("=== LOG DE EVENTOS DA FABRICA ===");
            writer.println("Simulacao da Semana Base: " + semana);
            writer.println("---------------------------------------------------------");

            writer.println("[" + LocalDateTime.now().format(dtf) + "] INICIO - Tratamento dos pedidos da semana " + semana);
            Thread.sleep(30); // Pausa estratégica para gerar milissegundos distintos no log
            writer.println("[" + LocalDateTime.now().format(dtf) + "] FIM - Tratamento dos pedidos da semana " + semana);

            writer.println("[" + LocalDateTime.now().format(dtf) + "] INICIO - Producao da semana " + (semana + 1));
            Thread.sleep(30);
            writer.println("[" + LocalDateTime.now().format(dtf) + "] FIM - Producao da semana " + (semana + 1));

            writer.println("[" + LocalDateTime.now().format(dtf) + "] INICIO - Entregas da semana " + (semana + 2));
            Thread.sleep(30);
            writer.println("[" + LocalDateTime.now().format(dtf) + "] FIM - Entregas da semana " + (semana + 2));

        } catch (Exception e) {}
    }

    public List<Pedido> getPedidosAprovados() { return pedidosAprovados; }
    public List<Pedido> getPedidosCancelados() { return pedidosCancelados; }
}