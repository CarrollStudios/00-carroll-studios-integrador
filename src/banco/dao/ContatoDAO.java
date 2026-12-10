package br.edu.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import br.edu.conexao.ConexaoMySQL;
import br.edu.modelo.Categoria;
import br.edu.modelo.Contato;

public class ContatoDAO {

    private Connection conexao;

    public ContatoDAO() {
        this.conexao = ConexaoMySQL.conectar();
    }

    // CADASTRAR CONTATO
    public boolean cadastrarContato(Contato contato) throws SQLException {

        String sql = "INSERT INTO contato "
                + "(login_usuario, nome, telefone, email, aniversario, "
                + "observacao, favorito, categoria) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, contato.getLoginUsuario());
            stmt.setString(2, contato.getNome());
            stmt.setString(3, contato.getTelefone());
            stmt.setString(4, contato.getEmail());

            if (contato.getAniversario() != null) {
                stmt.setDate(5, Date.valueOf(contato.getAniversario()));
            } else {
                stmt.setNull(5, Types.DATE);
            }

            stmt.setString(6, contato.getObservacao());
            stmt.setBoolean(7, contato.isFavorito());

            if (contato.getCategoria() != null) {
                stmt.setString(8, contato.getCategoria().getDescricao());
            } else {
                stmt.setNull(8, Types.VARCHAR);
            }

            return stmt.executeUpdate() > 0;
        }
    }

    // LISTAR CONTATOS
    public List<Contato> listarContatos(String loginUsuario)
            throws SQLException {

        List<Contato> contatos = new ArrayList<>();

        String sql = "SELECT * FROM contato "
                + "WHERE login_usuario = ? ORDER BY nome ASC";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, loginUsuario);

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    contatos.add(mapearContato(resultado));
                }
            }
        }

        return contatos;
    }

    // PESQUISAR POR ID
    public Contato pesquisarPorId(int idContato, String loginUsuario)
            throws SQLException {

        String sql = "SELECT * FROM contato "
                + "WHERE id_contato = ? AND login_usuario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idContato);
            stmt.setString(2, loginUsuario);

            try (ResultSet resultado = stmt.executeQuery()) {

                if (resultado.next()) {
                    return mapearContato(resultado);
                }
            }
        }

        return null;
    }

    // PESQUISAR POR NOME
    public List<Contato> pesquisarPorNome(String nome, String loginUsuario)
            throws SQLException {

        List<Contato> contatos = new ArrayList<>();

        String sql = "SELECT * FROM contato "
                + "WHERE login_usuario = ? AND nome LIKE ? "
                + "ORDER BY nome ASC";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, loginUsuario);
            stmt.setString(2, "%" + nome + "%");

            try (ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    contatos.add(mapearContato(resultado));
                }
            }
        }

        return contatos;
    }

    // EDITAR CONTATO
    public boolean editarContato(Contato contato) throws SQLException {

        String sql = "UPDATE contato SET nome = ?, telefone = ?, "
                + "email = ?, aniversario = ?, observacao = ?, "
                + "favorito = ?, categoria = ? "
                + "WHERE id_contato = ? AND login_usuario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());

            if (contato.getAniversario() != null) {
                stmt.setDate(4, Date.valueOf(contato.getAniversario()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setString(5, contato.getObservacao());
            stmt.setBoolean(6, contato.isFavorito());

            if (contato.getCategoria() != null) {
                stmt.setString(7, contato.getCategoria().getDescricao());
            } else {
                stmt.setNull(7, Types.VARCHAR);
            }

            stmt.setInt(8, contato.getIdContato());
            stmt.setString(9, contato.getLoginUsuario());

            return stmt.executeUpdate() > 0;
        }
    }

    // EXCLUIR CONTATO
    public boolean excluirContato(int idContato, String loginUsuario)
            throws SQLException {

        String sql = "DELETE FROM contato "
                + "WHERE id_contato = ? AND login_usuario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idContato);
            stmt.setString(2, loginUsuario);

            return stmt.executeUpdate() > 0;
        }
    }

    // ALTERAR FAVORITO
    public boolean alterarFavorito(int idContato, String loginUsuario,
            boolean favorito) throws SQLException {

        String sql = "UPDATE contato SET favorito = ? "
                + "WHERE id_contato = ? AND login_usuario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setBoolean(1, favorito);
            stmt.setInt(2, idContato);
            stmt.setString(3, loginUsuario);

            return stmt.executeUpdate() > 0;
        }
    }

    // CONVERTER RESULTADO DO BANCO EM OBJETO CONTATO
    private Contato mapearContato(ResultSet resultado) throws SQLException {

        Contato contato = new Contato();

        contato.setIdContato(resultado.getInt("id_contato"));
        contato.setLoginUsuario(resultado.getString("login_usuario"));
        contato.setNome(resultado.getString("nome"));
        contato.setTelefone(resultado.getString("telefone"));
        contato.setEmail(resultado.getString("email"));

        Date data = resultado.getDate("aniversario");

        if (data != null) {
            contato.setAniversario(data.toLocalDate());
        }

        contato.setObservacao(resultado.getString("observacao"));
        contato.setFavorito(resultado.getBoolean("favorito"));

        String categoria = resultado.getString("categoria");

        if (categoria != null && !categoria.trim().isEmpty()) {

            switch (categoria.trim().toLowerCase()) {

                case "família":
                case "familia":
                    contato.setCategoria(Categoria.FAMILIA);
                    break;

                case "trabalho":
                    contato.setCategoria(Categoria.TRABALHO);
                    break;

                case "amigos":
                    contato.setCategoria(Categoria.AMIGOS);
                    break;

                default:
                    contato.setCategoria(null);
                    break;
            }
        }

        return contato;
    }

    // FECHAR CONEXÃO
    public void fecharConexao() {

        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}
