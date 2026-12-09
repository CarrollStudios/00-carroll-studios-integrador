package br.com.carrollstudios.integrador.telas;

import br.com.carrollstudios.integrador.sessao.SessaoUsuario;
import br.edu.modelo.Usuario;
import br.edu.servico.UsuarioService;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class TelaLogin extends JFrame {
    private final UsuarioService usuarioService;
    private final JTextField campoUsuario = new JTextField(18);
    private final JPasswordField campoSenha = new JPasswordField(18);
    private final JLabel aviso = new JLabel(" ");

    public TelaLogin(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
        setTitle("Carroll Studios | Entrar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(criarPainel());
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel criarPainel() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(new Color(13, 11, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(8, 24, 8, 24);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("CARROLL STUDIOS", SwingConstants.CENTER);
        titulo.setForeground(new Color(196, 181, 253));
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        painel.add(titulo, c);

        c.gridy++;
        JLabel subtitulo = new JLabel("Entre na sua conta", SwingConstants.CENTER);
        subtitulo.setForeground(Color.WHITE);
        painel.add(subtitulo, c);

        c.gridy++;
        painel.add(rotulo("Usuário"), c);
        c.gridy++;
        painel.add(campoUsuario, c);
        c.gridy++;
        painel.add(rotulo("Senha (8 caracteres)"), c);
        c.gridy++;
        painel.add(campoSenha, c);

        c.gridy++;
        aviso.setForeground(new Color(248, 113, 113));
        painel.add(aviso, c);

        c.gridy++;
        JButton entrar = botao("Entrar");
        entrar.addActionListener(e -> entrar());
        painel.add(entrar, c);
        getRootPane().setDefaultButton(entrar);

        c.gridy++;
        JButton cadastro = new JButton("Criar uma conta");
        cadastro.addActionListener(e -> {
            new TelaCadastro(usuarioService).setVisible(true);
            dispose();
        });
        painel.add(cadastro, c);
        return painel;
    }

    private JLabel rotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(196, 181, 253));
        return label;
    }

    private JButton botao(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(new Color(139, 92, 246));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        return b;
    }

    private void entrar() {
        String nome = campoUsuario.getText().trim();
        String senha = new String(campoSenha.getPassword());
        try {
            Usuario usuario = usuarioService.autenticar(nome, senha);
            if (usuario == null) {
                aviso.setText("Usuário ou senha incorretos.");
                campoSenha.setText("");
                return;
            }
            SessaoUsuario sessao = new SessaoUsuario(usuario.getId(), usuario.getUsuario());
            new TelaMenu(sessao).setVisible(true);
            dispose();
        } catch (IOException | RuntimeException e) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível acessar usuarios.txt.\n" + e.getMessage(),
                    "Erro no login", JOptionPane.ERROR_MESSAGE);
        }
    }
}
