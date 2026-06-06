package app;

import telas.TelaPrincipal;
import javax.swing.SwingUtilities;

public class P2 {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO P2: INTERFACE GRÁFICA ---");        
        SwingUtilities.invokeLater(() -> {
            TelaPrincipal janela = new TelaPrincipal();
            janela.setVisible(true);
        });
    }
}