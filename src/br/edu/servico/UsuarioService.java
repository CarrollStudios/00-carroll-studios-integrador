package br.edu.servico;

import java.io.IOException;

import br.edu.modelo.Usuario;
import br.edu.persistencia.UsuarioDAO;

public class UsuarioService {

    private UsuarioDAO dao;

    public UsuarioService() {
        this.dao = new UsuarioDAO();
    }

    // Realiza a validação e o cadastro do usuário.
    public boolean cadastrar(Usuario usuario) throws IOException {

        // Verifica se o objeto recebido existe.
        if (usuario == null) {
            return false;
        }

        String nome = usuario.getUsuario();
        String senha = usuario.getSenha();

        // Verifica se os campos foram preenchidos.
        if (nome == null || senha == null) {
            return false;
        }

        if (nome.trim().isEmpty() || senha.trim().isEmpty()) {
            return false;
        }

        // Verifica a quantidade de caracteres do usuário.
        if (nome.length() < 4 || nome.length() > 12) {
            return false;
        }

        // Verifica o tamanho da senha.
        if (senha.length() != 8) {
            return false;
        }

        // Encaminha o cadastro para o DAO.
        return dao.cadastrar(usuario);
    }
    
   
    public Usuario autenticar(String nome, String senha)
    
    //impede a consulta com campos vazios
            throws IOException {
                
                if (nome == null || senha == null || nome.trim().isEmpty() || senha.trim().isEmpty()) {
                    return null;
                    }

// Encaminha a autenticação para o DAO.
        return dao.autenticarUsuario(nome, senha);
    }

}
