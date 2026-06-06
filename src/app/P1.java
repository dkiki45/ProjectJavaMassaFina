package app;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class P1 {
    public static void main(String[] args) {
        String arquivoCSV = "dados/entradas/pedidos_iniciais.csv";
        String arquivoBinario = "dados/binarios/dados_persistentes.dat";
        
        List<Pedido> pedidosLidos = new ArrayList<>();

        System.out.println("--- INICIANDO P1: LEITURA E SERIALIZAÇÃO ---");

        // Leitura arquivo csv
        try (BufferedReader br = new BufferedReader(new FileReader(arquivoCSV))) {
            String linha = br.readLine(); // Pula a primeira linha (cabeçalho)

            while ((linha = br.readLine()) != null) {
                String[] colunas = linha.split(";");
                
                // Extraindo os dados das colunas
                int semana = Integer.parseInt(colunas[0]);
                int numero = Integer.parseInt(colunas[1]);
                String cnpj = colunas[2];
                String forma = colunas[3];
                double quantidade = Double.parseDouble(colunas[4]);

                try {
                    // Tenta instanciar o pedido. Se os dados forem inválidos, estoura as nossas Exceções!
                    Pedido novoPedido = new Pedido(numero, cnpj, forma, quantidade, semana);
                    pedidosLidos.add(novoPedido);
                } catch (TipoMacarraoInvalidoException | QuantidadeInvalidaException e) {
                    // Tratamento da exceção: avisa no console, mas não trava o programa
                    System.err.println("ALERTA: Pedido ignorado. Motivo: " + e.getMessage());
                }
            }
            System.out.println("Sucesso: " + pedidosLidos.size() + " pedidos válidos foram carregados na memória.");

        } catch (IOException e) {
            System.err.println("Erro crítico: Não foi possível ler o arquivo CSV. " + e.getMessage());
            return; // Encerra o programa se não achar o arquivo
        }

        // Gravacao arquivo binario
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivoBinario))) {
            oos.writeObject(pedidosLidos);
            System.out.println("Sucesso: Objetos convertidos e salvos no arquivo binário.");
            System.out.println("Caminho do arquivo: " + arquivoBinario);

        } catch (IOException e) {
            System.err.println("Erro ao tentar salvar o arquivo binário: " + e.getMessage());
        }
    }
}