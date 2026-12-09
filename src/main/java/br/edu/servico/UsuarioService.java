package br.edu.servico;

import br.edu.modelo.Usuario;
import br.edu.persistencia.UsuarioDAO;
import java.io.IOException;

/** Regras de cadastro e autenticação. */
public class UsuarioService {
    private final UsuarioDAO dao = new UsuarioDAO();

    public boolean cadastrar(Usuario usuario) throws IOException {
        if (usuario == null || usuario.getUsuario() == null || usuario.getSenha() == null) return false;
        String nome = usuario.getUsuario().trim();
        String senha = usuario.getSenha();
        if (nome.length() < 4 || nome.length() > 12 || senha.length() != 8) return false;
        return dao.cadastrar(usuario);
    }

    public Usuario autenticar(String nome, String senha) throws IOException {
        if (nome == null || senha == null || nome.trim().isEmpty() || senha.isEmpty()) return null;
        return dao.autenticarUsuario(nome, senha);
    }
}
