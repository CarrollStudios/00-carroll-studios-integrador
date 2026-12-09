package br.com.carrollstudios.integrador.telas;

import br.edu.modelo.Usuario;
import br.edu.servico.UsuarioService;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class TelaCadastro extends JFrame {
    private final UsuarioService usuarioService;
    private final JTextField campoUsuario = new JTextField(18);
    private final JPasswordField campoSenha = new JPasswordField(18);
    private final JPasswordField campoConfirmacao = new JPasswordField(18);
    private final JLabel aviso = new JLabel(" ");

    public TelaCadastro(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
        setTitle("Carroll Studios | Criar conta");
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
        c.gridx = 0; c.gridy = 0; c.insets = new Insets(7, 24, 7, 24);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("CRIAR CONTA", SwingConstants.CENTER);
        titulo.setForeground(new Color(196, 181, 253));
        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        painel.add(titulo, c);
        c.gridy++; painel.add(rotulo("Usuário (4 a 12 caracteres)"), c);
        c.gridy++; painel.add(campoUsuario, c);
        c.gridy++; painel.add(rotulo("Senha (exatamente 8 caracteres)"), c);
        c.gridy++; painel.add(campoSenha, c);
        c.gridy++; painel.add(rotulo("Confirme a senha"), c);
        c.gridy++; painel.add(campoConfirmacao, c);
        c.gridy++;
        aviso.setForeground(new Color(248, 113, 113));
        painel.add(aviso, c);
        c.gridy++;
        JButton cadastrar = new JButton("Cadastrar");
        cadastrar.addActionListener(e -> cadastrar());
        painel.add(cadastrar, c);
        getRootPane().setDefaultButton(cadastrar);
        c.gridy++;
        JButton voltar = new JButton("Voltar ao login");
        voltar.addActionListener(e -> {
            new TelaLogin(usuarioService).setVisible(true);
            dispose();
        });
        painel.add(voltar, c);
        return painel;
    }

    private JLabel rotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(196, 181, 253));
        return label;
    }

    private void cadastrar() {
        String nome = campoUsuario.getText().trim();
        String senha = new String(campoSenha.getPassword());
        String confirmacao = new String(campoConfirmacao.getPassword());

        if (nome.length() < 4 || nome.length() > 12) {
            aviso.setText("O usuário deve ter de 4 a 12 caracteres.");
            return;
        }
        if (senha.length() != 8) {
            aviso.setText("A senha deve ter exatamente 8 caracteres.");
            return;
        }
        if (!senha.equals(confirmacao)) {
            aviso.setText("As senhas não coincidem.");
            return;
        }

        try {
            boolean criado = usuarioService.cadastrar(new Usuario(nome, senha));
            if (!criado) {
                aviso.setText("Esse usuário já existe ou os dados são inválidos.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Conta criada! Agora você pode entrar.");
            new TelaLogin(usuarioService).setVisible(true);
            dispose();
        } catch (IOException | RuntimeException e) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível salvar a conta.\n" + e.getMessage(),
                    "Erro no cadastro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
