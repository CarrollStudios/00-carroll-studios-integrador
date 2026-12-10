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

    public static String obterUrlAgenda(Properties p) { return ajustarUrlLocal(obrigatoria(p, "db.url.agenda")); }
    public static String obterUrlJogo(Properties p) { return ajustarUrlLocal(obrigatoria(p, "db.url.jogo")); }
    public static String obterUsuario(Properties p) { return obrigatoria(p, "db.usuario"); }
    public static String obterSenha(Properties p) { return p.getProperty("db.senha", ""); }

    public static String obterUrlServidor(String urlBanco) {
        int consulta = urlBanco.indexOf('?');
        String base = consulta < 0 ? urlBanco : urlBanco.substring(0, consulta);
        int separador = base.lastIndexOf('/');
        if (separador < 0) throw new IllegalArgumentException("URL JDBC inválida.");
        return base.substring(0, separador + 1)
                + (consulta < 0 ? "" : urlBanco.substring(consulta));
    }

    // Compatibilidade com configuracoes antigas do projeto, apenas no MySQL local.
    // Prefere TLS; a recuperacao RSA fica restrita ao servidor de loopback.
    private static String ajustarUrlLocal(String url) {
        if (!url.matches("(?i)jdbc:mysql://(?:localhost|127\\.0\\.0\\.1|\\[::1\\])(?::[0-9]+)?/[^?]*(?:\\?.*)?")) {
            return url;
        }
        if (!url.matches("(?i).*([?&])sslMode=.*")) {
            url = url.replaceAll("(?i)([?&])useSSL=false(?=&|$)", "$1sslMode=PREFERRED");
        }
        if (!url.matches("(?i).*([?&])allowPublicKeyRetrieval=.*")) {
            url += (url.contains("?") ? "&" : "?") + "allowPublicKeyRetrieval=true";
        }
        return url;
    }

    private static String obrigatoria(Properties p, String chave) {
        String valor = p.getProperty(chave);
        if (valor == null || valor.isBlank()) throw new IllegalStateException("Configuração obrigatória ausente: " + chave);
        return valor.trim();
    }
}
