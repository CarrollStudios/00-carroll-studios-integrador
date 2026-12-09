package banco;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/** Carrega as configurações locais dos dois bancos sem guardar credenciais no código. */
public final class ConfiguracaoBanco {
    private static final Path CONFIG_LOCAL = Paths.get("config.properties");
    private static final Path CONFIG_USUARIO = Paths.get(
            System.getProperty("user.home"), ".carrollstudios", "config.properties");

    private ConfiguracaoBanco() { }

    /** Usa a configuração da pasta de execução se existir; senão, usa a pasta pessoal. */
    public static Path caminhoConfiguracao() {
        return Files.exists(CONFIG_LOCAL) ? CONFIG_LOCAL : CONFIG_USUARIO;
    }

    public static Properties carregar() throws IOException {
        Path arquivo = caminhoConfiguracao();
        Files.createDirectories(arquivo.toAbsolutePath().getParent());
        if (Files.notExists(arquivo)) {
            throw new IOException("Arquivo de configuração não encontrado em: " + arquivo);
        }
        Properties propriedades = new Properties();
        try (InputStream entrada = Files.newInputStream(arquivo)) {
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
