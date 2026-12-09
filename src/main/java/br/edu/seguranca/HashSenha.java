package br.edu.seguranca;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class HashSenha {
    private static final int ITERACOES = 210000;
    private static final int TAMANHO_HASH = 256;
    private static final int TAMANHO_SALT = 16;
    private HashSenha() {}

    public static String gerarSalt() {
        byte[] salt = new byte[TAMANHO_SALT];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    public static String gerarHash(String senha, String salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] saltBytes = Base64.getDecoder().decode(salt);
        PBEKeySpec spec = new PBEKeySpec(senha.toCharArray(), saltBytes,
                ITERACOES, TAMANHO_HASH);
        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return Base64.getEncoder().encodeToString(
                    factory.generateSecret(spec).getEncoded());
        } finally {
            spec.clearPassword();
        }
    }

    public static boolean verificarSenha(String senha, String salt, String hash)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] calculado = Base64.getDecoder().decode(gerarHash(senha, salt));
        byte[] armazenado = Base64.getDecoder().decode(hash);
        return MessageDigest.isEqual(calculado, armazenado);
    }
}
