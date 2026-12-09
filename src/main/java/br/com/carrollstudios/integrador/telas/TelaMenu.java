package br.com.carrollstudios.integrador.telas;

import br.com.carrollstudios.integrador.sessao.SessaoUsuario;
import br.edu.servico.UsuarioService;
import javax.swing.*;
import java.awt.*;

public class TelaMenu extends JFrame {
    private final SessaoUsuario sessao;

    public TelaMenu(SessaoUsuario sessao) {
        this.sessao = sessao;
        setTitle("Carroll Studios | Menu principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 420);
        setLocationRelativeTo(null);
        setContentPane(criarPainel());
    }

    private JPanel criarPainel() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(new Color(13, 11, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(12, 24, 12, 24);
        JLabel titulo = new JLabel("Olá, " + sessao.getNomeUsuario() + "!");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(new Color(196, 181, 253));
        painel.add(titulo, c);

        c.gridy++;
        JLabel descricao = new JLabel("Escolha para onde deseja ir");
        descricao.setForeground(Color.WHITE);
        painel.add(descricao, c);

        c.gridy++;
        JButton agenda = new JButton("Agenda de Contatos");
        agenda.addActionListener(e -> {
            try {
                new ui.JanelaAgenda(sessao).setVisible(true);
            } catch (RuntimeException erro) {
                JOptionPane.showMessageDialog(this, "Não foi possível abrir a agenda.\\n" + erro.getMessage(),
                        "Agenda", JOptionPane.ERROR_MESSAGE);
            }
        });
        painel.add(agenda, c);

        c.gridy++;
        JButton botaoJogo = new JButton("Professor Rogério: Fora de Órbita");
        botaoJogo.addActionListener(e -> {
            try {
                jogo.Progresso.configurarUsuario(sessao.getIdUsuario());
                new jogo.TelaJogo();
            } catch (RuntimeException erro) {
                JOptionPane.showMessageDialog(this, "Não foi possível abrir o jogo.\\n" + erro.getMessage(),
                        "Jogo", JOptionPane.ERROR_MESSAGE);
            }
        });
        painel.add(botaoJogo, c);

        c.gridy++;
        JButton sair = new JButton("Sair da conta");
        sair.addActionListener(e -> {
            new TelaLogin(new UsuarioService()).setVisible(true);
            dispose();
        });
        painel.add(sair, c);
        return painel;
    }
}
