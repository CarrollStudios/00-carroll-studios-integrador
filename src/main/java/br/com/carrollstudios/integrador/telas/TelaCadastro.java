package br.com.carrollstudios.integrador.telas;

import br.edu.modelo.Usuario;
import br.edu.servico.UsuarioService;
import br.edu.telas.CampoArredondado;
import br.edu.telas.Estilo;
import br.edu.telas.FundoEstrelado;

import java.io.IOException;
import java.awt.Color;
import javax.swing.*;

public class TelaCadastro extends JFrame {
    private final UsuarioService usuarioService;
    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JPasswordField campoConfirmar;
    private JLabel aviso;

    public TelaCadastro(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
        setTitle("Carroll Studios · Cadastro");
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
        Color corRotulo = new Color(0xC9C1F2);

        JLabel cabecalho = Estilo.cabecalho();
        cabecalho.setBounds(x - 6, 26, 300, 64);
        fundo.add(cabecalho);

        JLabel titulo = Estilo.titulo("criar conta");
        titulo.setBounds(x, 104, largura, 36);
        fundo.add(titulo);

        JLabel subtitulo = Estilo.texto("preencha todos os campos", 14, Estilo.TEXTO_SUAVE);
        subtitulo.setBounds(x, 140, largura, 20);
        fundo.add(subtitulo);

        JLabel rotuloUsuario = Estilo.texto("usuário", 13, corRotulo);
        rotuloUsuario.setBounds(x, 172, largura, 18);
        fundo.add(rotuloUsuario);

        campoUsuario = CampoArredondado.texto("de 4 a 12 caracteres", CampoArredondado.ICONE_PESSOA);
        campoUsuario.setBounds(x, 194, largura, 46);
        fundo.add(campoUsuario);

        JLabel rotuloSenha = Estilo.texto("senha", 13, corRotulo);
        rotuloSenha.setBounds(x, 252, largura, 18);
        fundo.add(rotuloSenha);

        campoSenha = CampoArredondado.senha("exatamente 8 caracteres");
        campoSenha.setBounds(x, 274, largura, 46);
        fundo.add(campoSenha);

        JLabel rotuloConfirmar = Estilo.texto("confirmar senha", 13, corRotulo);
        rotuloConfirmar.setBounds(x, 332, largura, 18);
        fundo.add(rotuloConfirmar);

        campoConfirmar = CampoArredondado.senha("digite a senha de novo");
        campoConfirmar.setBounds(x, 354, largura, 46);
        fundo.add(campoConfirmar);

        aviso = Estilo.caixaAviso();
        aviso.setBounds(x, 414, largura, 38);
        fundo.add(aviso);

        JButton cadastrar = Estilo.botaoRoxo("Cadastrar");
        cadastrar.setBounds(x, 466, largura, 48);
        cadastrar.addActionListener(e -> cadastrar());
        fundo.add(cadastrar);
        getRootPane().setDefaultButton(cadastrar);

        JButton linkLogin = Estilo.link("já tem conta?", "voltar para o login");
        linkLogin.setBounds(x, 528, largura, 30);
        linkLogin.addActionListener(e -> voltarParaLogin());
        fundo.add(linkLogin);
    }

    private void cadastrar() {
        String nome = campoUsuario.getText().trim();
        String senha = new String(campoSenha.getPassword());
        String confirmacao = new String(campoConfirmar.getPassword());

        if (nome.isEmpty() || senha.isEmpty() || confirmacao.isEmpty()) {
            mostrarAviso("preencha todos os campos.");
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
        if (!senha.equals(confirmacao)) {
            mostrarAviso("as senhas não são iguais.");
            campoConfirmar.setText("");
            return;
        }

        try {
            if (!usuarioService.cadastrar(new Usuario(nome, senha))) {
                mostrarAviso("esse usuário já existe ou os dados são inválidos.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Conta criada! Agora você pode entrar.",
                    "Cadastro concluído", JOptionPane.INFORMATION_MESSAGE);
            voltarParaLogin();
        } catch (IOException | RuntimeException e) {
            mostrarAviso("não foi possível salvar a conta em usuarios.txt.");
        }
    }

    private void voltarParaLogin() {
        new TelaLogin(usuarioService).setVisible(true);
        dispose();
    }

    private void mostrarAviso(String mensagem) {
        aviso.setText(mensagem);
        aviso.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCadastro(new UsuarioService()).setVisible(true));
    }
}
