package br.edu.modelo;

public enum Categoria {

    FAMILIA("Família"),
    TRABALHO("Trabalho"),
    AMIGOS("Amigos");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
