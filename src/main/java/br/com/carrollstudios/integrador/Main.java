package br.com.carrollstudios.integrador;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;

/**
 * Ponto de entrada da aplicação integrada Carroll Studios.
 *
 * A tela inicial definitiva será substituída pelo fluxo de inicialização
 * e autenticação nas próximas etapas.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::abrirJanelaInicial);
    }

    private static void abrirJanelaInicial() {
        JFrame janela = new JFrame("Carroll Studios");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(900, 600);
        janela.setLocationRelativeTo(null);

        JLabel mensagem = new JLabel(
                "Carroll Studios — estrutura inicial do integrador",
                SwingConstants.CENTER
        );
        mensagem.setFont(new Font("SansSerif", Font.PLAIN, 20));

        janela.add(mensagem, BorderLayout.CENTER);
        janela.setVisible(true);
    }
}
