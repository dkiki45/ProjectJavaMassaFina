package telas;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.List;

/**
 * Interface Gráfica (GUI) do Programa P2.
 * Responsável por apresentar a simulação dinâmica do pipeline de produção.
 */
public class TelaPrincipal extends JFrame {

    private JComboBox<Integer> comboSemanas;
    private JTextArea areaLog;
    private JLabel lblAprovados;
    private JLabel lblCancelados;
    private JLabel lblStatus;
    private JLabel lblCicloVida; 

    public TelaPrincipal() {
        // Configurações e estilização básica da janela principal
        setTitle("Massa Fina - Painel de Simulacao");
        setSize(750, 500); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 247));

        // 1. Barra superior de controle (Dropdown e Botão)
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        painelTopo.setBackground(new Color(245, 245, 247));
        
        JLabel lblTituloCombo = new JLabel("Selecione a Semana:");
        lblTituloCombo.setFont(new Font("Arial", Font.BOLD, 13));
        painelTopo.add(lblTituloCombo);
        
        Integer[] semanas = {1, 2, 3, 4, 5, 6}; 
        comboSemanas = new JComboBox<>(semanas);
        comboSemanas.setFont(new Font("Arial", Font.PLAIN, 14));
        painelTopo.add(comboSemanas);

        JButton btnSimular = new JButton("Executar Simulacao");
        btnSimular.setFont(new Font("Arial", Font.BOLD, 13));
        painelTopo.add(btnSimular);
        add(painelTopo, BorderLayout.NORTH);

        // 2. Painel central (Logs e Métricas)
        JPanel painelCentro = new JPanel(new BorderLayout(10, 15));
        painelCentro.setBorder(new EmptyBorder(0, 15, 15, 15));
        painelCentro.setBackground(new Color(245, 245, 247));

        // Barra de ilustração do ciclo de vida exigida na documentação
        JPanel painelDiagrama = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelDiagrama.setBackground(new Color(230, 230, 250)); 
        painelDiagrama.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));
        
        lblCicloVida = new JLabel("Aguardando simulacao para exibir o ciclo...");
        lblCicloVida.setFont(new Font("Monospaced", Font.BOLD, 13));
        lblCicloVida.setForeground(Color.DARK_GRAY);
        painelDiagrama.add(lblCicloVida);
        painelCentro.add(painelDiagrama, BorderLayout.NORTH);

        // Placar de aprovações/cancelamentos da semana atual
        JPanel painelResultados = new JPanel(new BorderLayout(0, 10));
        painelResultados.setOpaque(false);
        JPanel painelMetricas = new JPanel(new GridLayout(1, 2, 10, 0));
        painelMetricas.setOpaque(false);

        lblAprovados = new JLabel("Novos Pedidos Aprovados: -", SwingConstants.CENTER);
        lblAprovados.setFont(new Font("Arial", Font.BOLD, 15));
        lblAprovados.setForeground(new Color(34, 139, 34));
        lblAprovados.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        lblCancelados = new JLabel("Novos Pedidos Cancelados: -", SwingConstants.CENTER);
        lblCancelados.setFont(new Font("Arial", Font.BOLD, 15));
        lblCancelados.setForeground(new Color(205, 92, 92));
        lblCancelados.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true));

        painelMetricas.add(lblAprovados);
        painelMetricas.add(lblCancelados);
        painelResultados.add(painelMetricas, BorderLayout.NORTH);

        // Console visual para o log do pipeline
        areaLog = new JTextArea();
        areaLog.setEditable(false);
        areaLog.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaLog.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollLog = new JScrollPane(areaLog);
        scrollLog.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        painelResultados.add(scrollLog, BorderLayout.CENTER);
        painelCentro.add(painelResultados, BorderLayout.CENTER);
        
        // Rodapé de status
        lblStatus = new JLabel(" Sistema pronto.");
        lblStatus.setFont(new Font("Arial", Font.PLAIN, 12));
        painelCentro.add(lblStatus, BorderLayout.SOUTH);
        add(painelCentro, BorderLayout.CENTER);

        // Atrela a lógica de negócio ao clique do botão
        btnSimular.addActionListener(e -> executarFluxoDeSimulacao());
    }

    /**
     * Recupera os dados binários e processa o Pipeline de Produção (Eventos Simultâneos).
     */
    @SuppressWarnings("unchecked")
    private void executarFluxoDeSimulacao() {
        int semana = (Integer) comboSemanas.getSelectedItem();
        
        lblCicloVida.setText(String.format("Mostrando atividades simultaneas ocorrendo na SEMANA %d", semana));
        areaLog.setText(""); 
        lblStatus.setText(" Status: Lendo dados persistentes...");

        // 1. Desserialização: Leitura do arquivo binário gerado pelo P1
        String arquivoBinario = "dados/binarios/dados_persistentes.dat";
        List<Pedido> pedidosRestaurados = null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivoBinario))) {
            pedidosRestaurados = (List<Pedido>) ois.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            areaLog.append("[ERRO] Arquivo nao encontrado. Rode o P1 primeiro.\n");
            return; 
        }

        // --- PIPELINE DE PRODUÇÃO (Simulação do gráfico em escada) ---
        
        // Pipeline 1: Pedidos entrando na recepção (Semana Atual)
        SimuladorFabrica motorPedidos = new SimuladorFabrica();
        motorPedidos.processarPedidosDaSemana(semana, pedidosRestaurados);
        int qtdPedidosAprovados = motorPedidos.getPedidosAprovados().size();
        
        // Pipeline 2: Pedidos sendo fabricados nas máquinas (Semana Anterior)
        int qtdFabricacao = 0;
        if (semana > 1) {
            SimuladorFabrica motorFab = new SimuladorFabrica();
            motorFab.processarPedidosDaSemana(semana - 1, pedidosRestaurados);
            qtdFabricacao = motorFab.getPedidosAprovados().size();
        }

        // Pipeline 3: Pedidos sendo entregues nos caminhões (Duas Semanas Atrás)
        int qtdEntrega = 0;
        if (semana > 2) {
            SimuladorFabrica motorEnt = new SimuladorFabrica();
            motorEnt.processarPedidosDaSemana(semana - 2, pedidosRestaurados);
            qtdEntrega = motorEnt.getPedidosAprovados().size();
        }

        // --- ATUALIZAÇÃO DA GUI ---
        lblAprovados.setText("Novos Pedidos Aprovados: " + qtdPedidosAprovados);
        lblCancelados.setText("Novos Pedidos Cancelados: " + motorPedidos.getPedidosCancelados().size());

        areaLog.append("=========== LINHA DE PRODUCAO NA SEMANA " + semana + " ===========\n\n");
        
        if (qtdPedidosAprovados > 0 || motorPedidos.getPedidosCancelados().size() > 0) {
            areaLog.append("[ ETAPA 1: RECEPÇÃO ]\n -> " + qtdPedidosAprovados + " pedidos validados e aprovados.\n\n");
        } else {
            areaLog.append("[ ETAPA 1: RECEPÇÃO ]\n -> Nenhum pedido novo nesta semana.\n\n");
        }

        if (semana > 1) {
            areaLog.append("[ ETAPA 2: FABRICAÇÃO ]\n -> " + qtdFabricacao + " pedidos nas maquinas (referentes a Sem " + (semana-1) + ").\n\n");
        } else {
            areaLog.append("[ ETAPA 2: FABRICAÇÃO ]\n -> Fabrica ociosa (nenhum pedido da semana anterior).\n\n");
        }

        if (semana > 2) {
            areaLog.append("[ ETAPA 3: ENTREGA ]\n -> " + qtdEntrega + " pedidos sendo despachados (referentes a Sem " + (semana-2) + ").\n\n");
        } else {
            areaLog.append("[ ETAPA 3: ENTREGA ]\n -> Caminhoes ociosos (nenhum pedido de 2 semanas atras).\n\n");
        }

        areaLog.append("=====================================================\n");
        
        // Aciona o motor para salvar todos os artefatos no disco
        motorPedidos.exportarPedidosCanceladosCSV();
        motorPedidos.exportarProgramacaoFabricacaoCSV();
        motorPedidos.exportarProgramacaoEntregasCSV();
        motorPedidos.exportarLogComTimestamp(semana);
        
        areaLog.append("[INFO] Arquivos CSV e Log (TXT) da Semana " + semana + " atualizados.\n");
        lblStatus.setText(" Status: Simulacao visualizada com sucesso.");
    }
}