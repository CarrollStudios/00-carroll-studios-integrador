package br.com.carrollstudios.integrador.telas;

import br.com.carrollstudios.integrador.sessao.SessaoUsuario;
import br.edu.modelo.Usuario;
import br.edu.servico.UsuarioService;
import br.edu.telas.CampoArredondado;
import br.edu.telas.Estilo;
import br.edu.telas.FundoEstrelado;

import java.io.IOException;
import javax.swing.*;

public class TelaLogin extends JFrame {
    private final UsuarioService usuarioService;
    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JLabel aviso;

    public TelaLogin(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
        setTitle("Carroll Studios · Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        ImageIcon icone = Estilo.imagem("/images/logo-simbolo.png", 64);
        if (icone != null) setIconImage(icone.getImage());

        FundoEstrelado fundo = new FundoEstrelado();
        montarTela(fundo);
        setContentPane(fundo);
        pack();
        setLocationRelativeTo(null);
    }

    private void montarTela(FundoEstrelado fundo) {
        int x = 48;
        int largura = 384;

        JLabel cabecalho = Estilo.cabecalho();
        cabecalho.setBounds(x - 6, 26, 300, 64);
        fundo.add(cabecalho);

        JLabel titulo = Estilo.titulo("boas-vindas!");
        titulo.setBounds(x, 104, largura, 36);
        fundo.add(titulo);

        JLabel subtitulo = Estilo.texto("entre para acessar a agenda e o jogo", 14, Estilo.TEXTO_SUAVE);
        subtitulo.setBounds(x, 140, largura, 20);
        fundo.add(subtitulo);

        JLabel rotuloUsuario = Estilo.texto("usuário", 13, new java.awt.Color(0xC9C1F2));
        rotuloUsuario.setBounds(x, 176, largura, 18);
        fundo.add(rotuloUsuario);

        campoUsuario = CampoArredondado.texto("seu usuário", CampoArredondado.ICONE_PESSOA);
        campoUsuario.setBounds(x, 198, largura, 46);
        fundo.add(campoUsuario);

        JLabel dicaUsuario = Estilo.texto("de 4 a 12 caracteres", 12, Estilo.TEXTO_DICA);
        dicaUsuario.setBounds(x, 248, largura, 16);
        fundo.add(dicaUsuario);

        JLabel rotuloSenha = Estilo.texto("senha", 13, new java.awt.Color(0xC9C1F2));
        rotuloSenha.setBounds(x, 282, largura, 18);
        fundo.add(rotuloSenha);

        campoSenha = CampoArredondado.senha("sua senha");
        campoSenha.setBounds(x, 304, largura, 46);
        fundo.add(campoSenha);

        JLabel dicaSenha = Estilo.texto("exatamente 8 caracteres", 12, Estilo.TEXTO_DICA);
        dicaSenha.setBounds(x, 354, largura, 16);
        fundo.add(dicaSenha);

        aviso = Estilo.caixaAviso();
        aviso.setBounds(x, 384, largura, 38);
        fundo.add(aviso);

        JButton entrar = Estilo.botaoRoxo("Entrar");
        entrar.setBounds(x, 438, largura, 48);
        entrar.addActionListener(e -> entrar());
        fundo.add(entrar);
        getRootPane().setDefaultButton(entrar);

        JButton cadastro = Estilo.link("não tem conta?", "cadastre-se");
        cadastro.setBounds(x, 500, largura, 30);
        cadastro.addActionListener(e -> {
            new TelaCadastro(usuarioService).setVisible(true);
            dispose();
        });
        fundo.add(cadastro);
    }

    private void entrar() {
        String nome = campoUsuario.getText().trim();
        String senha = new String(campoSenha.getPassword());
        if (nome.isEmpty() || senha.isEmpty()) {
            mostrarAviso("preencha o usuário e a senha.");
            return;
        }
        if (nome.length() < 4 || nome.length() > 12) {
            mostrarAviso("o usuário deve ter de 4 a 12 caracteres.");
            return;
        }
        if (senha.length() != 8) {
            mostrarAviso("a senha deve ter exatamente 8 caracteres.");
            return;
        }

        try {
            Usuario usuario = usuarioService.autenticar(nome, senha);
            if (usuario == null) {
                mostrarAviso("usuário ou senha incorretos.");
                campoSenha.setText("");
                return;
            }
            new TelaMenu(new SessaoUsuario(usuario.getId(), usuario.getUsuario())).setVisible(true);
            dispose();
        } catch (IOException | RuntimeException e) {
            mostrarAviso("não foi possível acessar usuarios.txt.");
        }
    }

    private void mostrarAviso(String mensagem) {
        aviso.setText(mensagem);
        aviso.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin(new UsuarioService()).setVisible(true));
    }
}
