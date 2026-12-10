package br.com.carrollstudios.integrador;

import br.com.carrollstudios.integrador.telas.TelaLogin;
import br.edu.servico.UsuarioService;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Ponto de entrada do aplicativo desktop Carroll Studios. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                ConfiguradorMySQL.configurarSeNecessario();
                PreparadorBancos.preparar(null);
                UsuarioService usuarioService = new UsuarioService();
                new TelaLogin(usuarioService).setVisible(true);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(null,
                        "Não foi possível iniciar o sistema de login.\n" + e.getMessage(),
                        "Falha na inicialização", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
