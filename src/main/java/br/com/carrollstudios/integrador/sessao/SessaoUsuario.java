package br.com.carrollstudios.integrador.sessao;

import java.util.Objects;

/** Identidade da pessoa autenticada, compartilhada pelos módulos. */
public final class SessaoUsuario {
    private final int idUsuario;
    private final String nomeUsuario;

    public SessaoUsuario(int idUsuario, String nomeUsuario) {
        if (idUsuario <= 0) throw new IllegalArgumentException("ID de usuário inválido.");
        if (nomeUsuario == null || nomeUsuario.isBlank()) {
            throw new IllegalArgumentException("Nome de usuário vazio.");
        }
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
    }

    public int getIdUsuario() { return idUsuario; }
    public String getNomeUsuario() { return nomeUsuario; }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof SessaoUsuario outra)) return false;
        return idUsuario == outra.idUsuario && nomeUsuario.equals(outra.nomeUsuario);
    }

    @Override
    public int hashCode() { return Objects.hash(idUsuario, nomeUsuario); }
}
