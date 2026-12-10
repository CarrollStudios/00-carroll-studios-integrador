
package br.edu.modelo;

import java.time.LocalDate;

public class Contato {

    private int idContato;
    private String loginUsuario;
    private String nome;
    private String telefone;
    private String email;
    private LocalDate aniversario;
    private String observacao;
    private boolean favorito;
    private Categoria categoria;

    // Construtor vazio
    public Contato() {
    }

    // Construtor completo
    public Contato(int idContato, String loginUsuario, String nome,
            String telefone, String email, LocalDate aniversario,
            String observacao, boolean favorito, Categoria categoria) {

        this.idContato = idContato;
        this.loginUsuario = loginUsuario;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.aniversario = aniversario;
        this.observacao = observacao;
        this.favorito = favorito;
        this.categoria = categoria;
    }

    // Construtor para cadastro
    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public int getIdContato() {
        return idContato;
    }

    public void setIdContato(int idContato) {
        this.idContato = idContato;
    }

    public String getLoginUsuario() {
        return loginUsuario;
    }

    public void setLoginUsuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getAniversario() {
        return aniversario;
    }

    public void setAniversario(LocalDate aniversario) {
        this.aniversario = aniversario;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Nome: " + nome
                + "\nTelefone: " + telefone
                + "\nEmail: " + (email != null ? email : "Não informado")
                + "\nAniversário: " + (aniversario != null ? aniversario : "Não informado")
                + "\nObservação: " + (observacao != null ? observacao : "Não informada")
                + "\nCategoria: " + (categoria != null ? categoria : "Não definida")
                + "\nFavorito: " + (favorito ? "Sim" : "Não");
    }
}
