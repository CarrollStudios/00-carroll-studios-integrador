
package br.edu.controle;

import java.sql.SQLException;
import java.util.List;

import br.edu.dao.ContatoDAO;
import br.edu.modelo.Contato;

public class AgendaController {

    private final ContatoDAO dao;
    private String loginUsuario;

    public AgendaController(ContatoDAO dao, String loginUsuario) {
        this.dao = dao;
        this.loginUsuario = loginUsuario;
    }

    // VALIDAR CONTATO
    public String validar(Contato contato) {

        if (contato == null) {
            return "Contato não informado.";
        }

        if (contato.getNome() == null ||
                contato.getNome().trim().isEmpty()) {
            return "O nome é obrigatório.";
        }

        if (contato.getTelefone() == null ||
                contato.getTelefone().trim().isEmpty()) {
            return "O telefone é obrigatório.";
        }

        if (loginUsuario == null ||
                loginUsuario.trim().isEmpty()) {
            return "Login do usuário não informado.";
        }

        return null;
    }

    // CADASTRAR
    public boolean adicionarContato(Contato contato)
            throws SQLException {

        String erro = validar(contato);

        if (erro != null) {
            return false;
        }

        contato.setLoginUsuario(loginUsuario);

        return dao.cadastrarContato(contato);
    }

    // LISTAR
    public List<Contato> listarContatos() throws SQLException {
        return dao.listarContatos(loginUsuario);
    }

    // PESQUISAR POR ID
    public Contato pesquisarContatoPorId(int id) throws SQLException {
        return dao.pesquisarPorId(id, loginUsuario);
    }

    // PESQUISAR POR NOME
    public List<Contato> pesquisarContatosPorNome(String nome)
            throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {
            return listarContatos();
        }

        return dao.pesquisarPorNome(nome.trim(), loginUsuario);
    }

    // ATUALIZAR
    public boolean atualizarContato(Contato contato)
            throws SQLException {

        String erro = validar(contato);

        if (erro != null) {
            return false;
        }

        contato.setLoginUsuario(loginUsuario);

        return dao.editarContato(contato);
    }

    // ALTERAR FAVORITO
    public boolean alterarFavorito(int id, boolean favorito)
            throws SQLException {

        return dao.alterarFavorito(id, loginUsuario, favorito);
    }

    // EXCLUIR
    public boolean excluirContato(int id) throws SQLException {
        return dao.excluirContato(id, loginUsuario);
    }

    // ALTERAR LOGIN DO USUÁRIO
    public void setLoginUsuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    // ENCERRAR CONEXÃO
    public void encerrar() {
        dao.fecharConexao();
    }
}

