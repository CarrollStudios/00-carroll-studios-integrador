package banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoMySQL {
    /** Conexão exclusiva com o banco da agenda de contatos. */
    public static Connection conectar() {
        try {
            DriverManager.setLoginTimeout(3);
            Properties propriedades = ConfiguracaoBanco.carregar();
            return DriverManager.getConnection(
                    ConfiguracaoBanco.obterUrlAgenda(propriedades),
                    ConfiguracaoBanco.obterUsuario(propriedades),
                    ConfiguracaoBanco.obterSenha(propriedades));
        } catch (java.io.IOException | IllegalStateException e) {
            System.out.println("Configuração do banco da agenda indisponível: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco da agenda: " + e.getMessage());
            return null;
        }
    }
}
