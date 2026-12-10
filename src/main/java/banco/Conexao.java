package banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexao {
    /** Conecta ao servidor MySQL sem selecionar um schema, para criar o banco do jogo. */
    public static Connection conectarServidor() {
        try {
            DriverManager.setLoginTimeout(3);
            Properties propriedades = ConfiguracaoBanco.carregar();
            String urlServidor = ConfiguracaoBanco.obterUrlServidor(
                    ConfiguracaoBanco.obterUrlJogo(propriedades));
            return DriverManager.getConnection(urlServidor,
                    ConfiguracaoBanco.obterUsuario(propriedades),
                    ConfiguracaoBanco.obterSenha(propriedades));
        } catch (java.io.IOException | IllegalStateException e) {
            System.out.println("Configuração do servidor MySQL indisponível: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao servidor MySQL: " + e.getMessage());
            return null;
        }
    }

    /** Conexão exclusiva com o banco de progresso do jogo. */
    public static Connection conectar() {
        try {
            Properties propriedades = ConfiguracaoBanco.carregar();
            return DriverManager.getConnection(
                    ConfiguracaoBanco.obterUrlJogo(propriedades),
                    ConfiguracaoBanco.obterUsuario(propriedades),
                    ConfiguracaoBanco.obterSenha(propriedades));
        } catch (java.io.IOException | IllegalStateException e) {
            System.out.println("Configuração do banco do jogo indisponível: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco do jogo: " + e.getMessage());
            return null;
        }
    }
}
