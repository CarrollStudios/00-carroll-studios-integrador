package banco;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/** Carrega as configurações locais dos dois bancos sem guardar credenciais no código. */
public final class ConfiguracaoBanco {
    private static final Path ARQUIVO = Paths.get("config.properties");
    private ConfiguracaoBanco() { }

    public static Properties carregar() throws IOException {
        if (Files.notExists(ARQUIVO)) {
            throw new IOException("Arquivo config.properties não encontrado. Copie config.properties.example e informe os dados do MySQL.");
        }
        Properties propriedades = new Properties();
        try (InputStream entrada = Files.newInputStream(ARQUIVO)) {
            propriedades.load(entrada);
        }
        return propriedades;
    }

    public static String obterUrlAgenda(Properties p) { return obrigatoria(p, "db.url.agenda"); }
    public static String obterUrlJogo(Properties p) { return obrigatoria(p, "db.url.jogo"); }
    public static String obterUsuario(Properties p) { return obrigatoria(p, "db.usuario"); }
    public static String obterSenha(Properties p) { return p.getProperty("db.senha", ""); }

    public static String obterUrlServidor(String urlBanco) {
        int separador = urlBanco.lastIndexOf('/');
        if (separador < 0) throw new IllegalArgumentException("URL JDBC inválida: " + urlBanco);
        return urlBanco.substring(0, separador + 1);
    }

    private static String obrigatoria(Properties p, String chave) {
        String valor = p.getProperty(chave);
        if (valor == null || valor.isBlank()) throw new IllegalStateException("Configuração obrigatória ausente: " + chave);
        return valor.trim();
    }
}
