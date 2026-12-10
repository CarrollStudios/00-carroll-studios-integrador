package br.com.carrollstudios.integrador;

import banco.ConfiguracaoBanco;
import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.nio.file.*;
import java.sql.*;
import java.util.Properties;
import java.util.Arrays;

/** Configuração local, sem alterar bancos ou contas existentes. */
public final class ConfiguradorMySQL {
    private ConfiguradorMySQL() {}

    public static void configurarSeNecessario() {
        Properties anterior = new Properties();
        try {
            anterior = ConfiguracaoBanco.carregar();
            testar(anterior);
            return;
        } catch (Exception e) {
            // Permite corrigir uma configuração ausente ou inválida.
        }
        JTextField usuario = new JTextField(anterior.getProperty("db.usuario", "root"), 22);
        JPasswordField senha = new JPasswordField(22);
        JPanel painel = new JPanel(new GridLayout(0, 1, 4, 4));
        painel.add(new JLabel("Configure o MySQL local (localhost:3306)."));
        painel.add(new JLabel("Usuário MySQL:"));
        painel.add(usuario);
        painel.add(new JLabel("Senha MySQL:"));
        painel.add(senha);
        painel.add(new JLabel("As credenciais serão salvas em um arquivo local."));
        Object[] opcoes = {"Testar e salvar", "Site oficial do MySQL", "Agora não"};
        while (true) {
            int escolha = JOptionPane.showOptionDialog(null, painel, "Carroll Studios - MySQL",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opcoes, opcoes[0]);
            if (escolha == 1) {
                try {
                    Desktop.getDesktop().browse(URI.create("https://dev.mysql.com/downloads/mysql/"));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Acesse https://dev.mysql.com/downloads/mysql/");
                }
                continue;
            }
            if (escolha != 0) return;
            char[] caracteres = senha.getPassword();
            Properties nova = new Properties();
            nova.putAll(anterior);
            nova.putIfAbsent("db.url.agenda", "jdbc:mysql://localhost:3306/agenda_contatos?sslMode=PREFERRED&serverTimezone=UTC");
            nova.putIfAbsent("db.url.jogo", "jdbc:mysql://localhost:3306/professor_rogerio?sslMode=PREFERRED&serverTimezone=UTC");
            nova.setProperty("db.usuario", usuario.getText().trim());
            nova.setProperty("db.senha", new String(caracteres));
            Arrays.fill(caracteres, '\0');
            try {
                testar(nova);
                Path destino = ConfiguracaoBanco.caminhoConfiguracao().toAbsolutePath();
                Files.createDirectories(destino.getParent());
                Path temporario = Files.createTempFile(destino.getParent(), "mysql-", ".tmp");
                try {
                    try (java.io.OutputStream out = Files.newOutputStream(temporario)) {
                        nova.store(out, "Configuracao local Carroll Studios");
                    }
                    Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
                } finally {
                    Files.deleteIfExists(temporario);
                }
                senha.setText("");
                JOptionPane.showMessageDialog(null, "Conexão validada e configuração salva.");
                return;
            } catch (Exception e) {
                senha.setText("");
                JOptionPane.showMessageDialog(null,
                        "Não foi possível conectar ou salvar a configuração. Verifique o serviço MySQL, usuário e senha.",
                        "Configuração MySQL", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private static void testar(Properties p) throws SQLException {
        DriverManager.setLoginTimeout(3);
        String usuario = ConfiguracaoBanco.obterUsuario(p);
        String senha = ConfiguracaoBanco.obterSenha(p);
        for (String url : new String[]{ConfiguracaoBanco.obterUrlAgenda(p), ConfiguracaoBanco.obterUrlJogo(p)}) {
            String servidor = ConfiguracaoBanco.obterUrlServidor(url);
            try (Connection c = DriverManager.getConnection(servidor
                    + (servidor.contains("?") ? "&" : "?")
                    + "connectTimeout=3000&socketTimeout=5000", usuario, senha)) {
                if (!c.isValid(3)) throw new SQLException("Conexão inválida");
            }
        }
    }
}
