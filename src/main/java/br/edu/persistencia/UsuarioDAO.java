package br.edu.persistencia;

import br.edu.modelo.Usuario;
import br.edu.seguranca.HashSenha;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;

/** Persistência das contas exclusivamente no arquivo usuarios.txt. */
public class UsuarioDAO {
    private final Path arquivo;

    public UsuarioDAO() {
        Path pastaDados = Paths.get(System.getProperty("user.home"), ".carrollstudios");
        Path arquivoAtual = Paths.get("usuarios.txt");
        this.arquivo = pastaDados.resolve("usuarios.txt");
        try {
            Files.createDirectories(pastaDados);
            // Migra o arquivo antigo da pasta de execução sem apagar a cópia original.
            if (Files.notExists(arquivo) && Files.exists(arquivoAtual)) {
                Files.copy(arquivoAtual, arquivo, StandardCopyOption.COPY_ATTRIBUTES);
            }
            if (Files.notExists(arquivo)) Files.createFile(arquivo);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível preparar o arquivo de contas em " + arquivo, e);
        }
    }

    public boolean cadastrar(Usuario usuario) throws IOException {
        if (usuario == null || usuario.getUsuario() == null || usuario.getSenha() == null) return false;
        String nome = usuario.getUsuario().trim();
        String senha = usuario.getSenha();
        if (nome.length() < 4 || nome.length() > 12 || senha.length() != 8
                || nome.contains(";") || nome.contains("\n") || nome.contains("\r")
                || senha.contains(";") || senha.contains("\n") || senha.contains("\r")) return false;
        if (usuarioExiste(nome)) return false;

        try {
            int id = gerarProximoId();
            String salt = HashSenha.gerarSalt();
            String hash = HashSenha.gerarHash(senha, salt);
            try (BufferedWriter writer = Files.newBufferedWriter(arquivo,
                    StandardCharsets.UTF_8, StandardOpenOption.APPEND)) {
                writer.write(id + ";" + nome + ";" + salt + ";" + hash);
                writer.newLine();
            }
            usuario.setId(id);
            return true;
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IOException("Não foi possível proteger a senha.", e);
        }
    }

    public Usuario autenticarUsuario(String nome, String senha) throws IOException {
        if (nome == null || senha == null) return null;
        nome = nome.trim();
        if (nome.length() < 4 || nome.length() > 12 || senha.length() != 8) return null;
        for (String linha : Files.readAllLines(arquivo, StandardCharsets.UTF_8)) {
            String[] dados = linha.split(";", 4);
            if (dados.length == 4 && dados[1].equals(nome)) {
                try {
                    if (HashSenha.verificarSenha(senha, dados[2], dados[3])) {
                        Usuario usuario = new Usuario(nome, senha);
                        usuario.setId(Integer.parseInt(dados[0]));
                        return usuario;
                    }
                } catch (NoSuchAlgorithmException | InvalidKeySpecException | NumberFormatException e) {
                    throw new IOException("Não foi possível validar a conta.", e);
                }
            }
        }
        return null;
    }

    private boolean usuarioExiste(String nome) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";", 4);
                if (dados.length == 4 && dados[1].equals(nome)) return true;
            }
        }
        return false;
    }

    private int gerarProximoId() throws IOException {
        int maior = 0;
        for (String linha : Files.readAllLines(arquivo, StandardCharsets.UTF_8)) {
            String[] dados = linha.split(";", 4);
            if (dados.length == 4) {
                try { maior = Math.max(maior, Integer.parseInt(dados[0])); }
                catch (NumberFormatException e) {
                    throw new IOException("Arquivo de usuários contém ID inválido.", e);
                }
            }
        }
        if (maior == Integer.MAX_VALUE) throw new IOException("Limite de IDs atingido.");
        return maior + 1;
    }
}
