package br.com.carrollstudios.integrador.sessao;

import java.util.Objects;

/**
 * Representa a conta autenticada durante a execução do integrador.
 *
 * O nome de usuário será a identidade compartilhada entre os módulos.
 * O identificador numérico necessário ao banco do jogo será resolvido
 * separadamente, sem alterar o formato de armazenamento do login (.txt).
 */
public final class SessaoUsuario {

    private final String nomeUsuario;

    public SessaoUsuario(String nomeUsuario) {
        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new IllegalArgumentException("O nome de usuário não pode estar vazio.");
        }

        this.nomeUsuario = nomeUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof SessaoUsuario outra)) {
            return false;
        }
        return nomeUsuario.equals(outra.nomeUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeUsuario);
    }
}
