
package banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.io.FileInputStream;
import java.io.IOException;

import java.util.Properties;

public class InicializadorBanco {

    private static final String NOME_BANCO = "agenda_contatos";
    private static final String NOME_TABELA = "contato";

    private static Properties carregarConfiguracoes()
            throws IOException {

        Properties propriedades = new Properties();

        try (FileInputStream arquivo =
                new FileInputStream("config.properties")) {

            propriedades.load(arquivo);
        }

        return propriedades;
    }

    private static String obterUrlServidor(String url) {
        return url.substring(0, url.lastIndexOf("/") + 1);
    }

    // VERIFICAR VERSÃO DO MYSQL

    public static void verificarVersaoMySQL() {

        try {
            Properties propriedades = carregarConfiguracoes();

            String url = ConfiguracaoBanco.obterUrlAgenda(propriedades);
            String usuario = ConfiguracaoBanco.obterUsuario(propriedades);
            String senha = ConfiguracaoBanco.obterSenha(propriedades);

            try (Connection conexao = DriverManager.getConnection(
                    obterUrlServidor(url), usuario, senha)) {

                String versao = conexao.getMetaData()
                        .getDatabaseProductVersion();

                System.out.println("Versão do MySQL: " + versao);
            }

        } catch (IOException | SQLException e) {
            System.out.println("Erro ao verificar versão do MySQL: "
                    + e.getMessage());
        }
    }

    // VERIFICAR EXISTÊNCIA DO BANCO

    public static boolean verificarBanco() {

        try {
            Properties propriedades = carregarConfiguracoes();

            String url = ConfiguracaoBanco.obterUrlAgenda(propriedades);
            String usuario = ConfiguracaoBanco.obterUsuario(propriedades);
            String senha = ConfiguracaoBanco.obterSenha(propriedades);

            try (Connection conexao = DriverManager.getConnection(
                    obterUrlServidor(url), usuario, senha);

                 ResultSet resultado =
                    conexao.getMetaData().getCatalogs()) {

                while (resultado.next()) {

                    if (NOME_BANCO.equals(resultado.getString(1))) {
                        System.out.println(
                                "Banco agenda_contatos encontrado!");
                        return true;
                    }
                }
            }

            System.out.println("Banco agenda_contatos não encontrado!");
            return false;

        } catch (IOException | SQLException e) {
            System.out.println("Erro ao verificar banco: "
                    + e.getMessage());
            return false;
        }
    }

    // CRIAR BANCO

    public static boolean criarBanco(boolean autorizarCriacao) {

        if (!autorizarCriacao) {
            System.out.println("Criação do banco cancelada.");
            return false;
        }

        try {
            Properties propriedades = carregarConfiguracoes();

            String url = ConfiguracaoBanco.obterUrlAgenda(propriedades);
            String usuario = ConfiguracaoBanco.obterUsuario(propriedades);
            String senha = ConfiguracaoBanco.obterSenha(propriedades);

            try (Connection conexao = DriverManager.getConnection(
                    obterUrlServidor(url), usuario, senha);

                 Statement comando = conexao.createStatement()) {

                comando.executeUpdate(
                        "CREATE DATABASE IF NOT EXISTS " + NOME_BANCO
                );

                System.out.println(
                        "Banco agenda_contatos criado com sucesso!");

                return true;
            }

        } catch (IOException | SQLException e) {
            System.out.println("Erro ao criar banco: "
                    + e.getMessage());
            return false;
        }
    }

    // PREPARAR BANCO

    public static boolean prepararBanco(boolean autorizarCriacao) {

        if (verificarBanco()) {
            return true;
        }

        return criarBanco(autorizarCriacao);
    }

    // VERIFICAR EXISTÊNCIA DA TABELA

    public static boolean verificarTabela() {

        String sql = "SELECT COUNT(*) FROM information_schema.tables "
                + "WHERE table_schema = ? AND table_name = ?";

        try (Connection conexao = ConexaoMySQL.conectar()) {

            if (conexao == null) {
                System.out.println(
                        "Não foi possível conectar ao banco.");
                return false;
            }

            try (PreparedStatement comando =
                    conexao.prepareStatement(sql)) {

                comando.setString(1, NOME_BANCO);
                comando.setString(2, NOME_TABELA);

                try (ResultSet resultado = comando.executeQuery()) {

                    if (resultado.next() && resultado.getInt(1) > 0) {
                        System.out.println("Tabela contato encontrada!");
                        return true;
                    }
                }
            }

            System.out.println("Tabela contato não encontrada!");
            return false;

        } catch (SQLException e) {
            System.out.println("Erro ao verificar tabela: "
                    + e.getMessage());
            return false;
        }
    }

    // CRIAR TABELA

    public static boolean criarTabela(boolean autorizarCriacao) {

        if (!autorizarCriacao) {
            System.out.println("Criação da tabela cancelada.");
            return false;
        }

        String sql = """
                CREATE TABLE IF NOT EXISTS contato (
                    id_contato INT NOT NULL AUTO_INCREMENT,
                    login_usuario VARCHAR(50) NOT NULL,
                    nome VARCHAR(100) NOT NULL,
                    telefone VARCHAR(20) NOT NULL,
                    email VARCHAR(100),
                    aniversario DATE,
                    observacao VARCHAR(255),
                    favorito BOOLEAN NOT NULL DEFAULT FALSE,
                    categoria ENUM('Trabalho', 'Família', 'Amigos') NULL,
                    PRIMARY KEY (id_contato)
                )
                """;

        try (Connection conexao = ConexaoMySQL.conectar()) {

            if (conexao == null) {
                System.out.println(
                        "Não foi possível conectar ao banco.");
                return false;
            }

            try (Statement comando = conexao.createStatement()) {

                comando.executeUpdate(sql);

                System.out.println(
                        "Tabela contato criada com sucesso!");

                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: "
                    + e.getMessage());
            return false;
        }
    }

    // PREPARAR TABELA

    public static boolean prepararTabela(boolean autorizarCriacao) {

        if (verificarTabela()) {
            return true;
        }

        return criarTabela(autorizarCriacao);
    }
}
