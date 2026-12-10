package br.com.carrollstudios.integrador;

import java.awt.Component;
import java.io.IOException;
import java.sql.Connection;
import java.util.Properties;

import javax.swing.JOptionPane;

import banco.ConfiguracaoBanco;
import banco.Conexao;
import banco.InicializadorBanco;
import banco.InicializadorBancoJogo;

/**
 * Verifica os bancos locais. Nenhum schema ou tabela é criado sem autorização
 * explícita da pessoa que está usando o aplicativo.
 */
public final class PreparadorBancos {
    private PreparadorBancos() { }

    public static void preparar(Component parent) {
        final Properties propriedades;
        try {
            propriedades = ConfiguracaoBanco.carregar();
            ConfiguracaoBanco.obterUrlAgenda(propriedades);
            ConfiguracaoBanco.obterUrlJogo(propriedades);
            ConfiguracaoBanco.obterUsuario(propriedades);
        } catch (IOException | IllegalStateException e) {
            JOptionPane.showMessageDialog(parent,
                    "O MySQL ainda não está configurado. O login continuará funcionando; "
                    + "a agenda ficará indisponível e o jogo usará o salvamento local.\n\n"
                    + "Para habilitar o MySQL, copie config.properties.example para: "
                    + ConfiguracaoBanco.caminhoConfiguracao() + " e preencha as credenciais. "
                    + "Nenhuma instalação ou criação de banco será feita sem sua autorização.",
                    "Configuração do MySQL", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        try (Connection servidor = Conexao.conectarServidor()) {
            if (servidor == null) {
                JOptionPane.showMessageDialog(parent,
                        "Não foi possível acessar o servidor MySQL. Verifique se ele está instalado, "
                        + "iniciado e se as credenciais em config.properties estão corretas. "
                        + "O aplicativo continuará sem acesso ao banco.",
                        "MySQL indisponível", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent,
                    "Não foi possível verificar o MySQL: " + e.getMessage()
                    + "\nO aplicativo continuará sem acesso ao banco.",
                    "MySQL indisponível", JOptionPane.WARNING_MESSAGE);
            return;
        }

        prepararAgenda(parent);
        prepararJogo(parent);
    }

    private static void prepararAgenda(Component parent) {
        try {
            if (!InicializadorBanco.prepararBanco(false)) {
                int resposta = JOptionPane.showConfirmDialog(parent,
                        "O banco agenda_contatos não existe. Deseja autorizar sua criação?",
                        "Criar banco da agenda", JOptionPane.YES_NO_OPTION);
                if (resposta != JOptionPane.YES_OPTION || !InicializadorBanco.prepararBanco(true)) {
                    return;
                }
            }

            if (!InicializadorBanco.prepararTabela(false)) {
                int resposta = JOptionPane.showConfirmDialog(parent,
                        "A tabela de contatos não existe. Deseja autorizar sua criação?",
                        "Preparar agenda", JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    InicializadorBanco.prepararTabela(true);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent,
                    "Não foi possível preparar a agenda: " + e.getMessage(),
                    "Agenda indisponível", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void prepararJogo(Component parent) {
        try {
            InicializadorBancoJogo inicializador = new InicializadorBancoJogo();
            if (!inicializador.bancoExiste()) {
                int resposta = JOptionPane.showConfirmDialog(parent,
                        "O banco professor_rogerio não existe. Deseja autorizar sua criação?",
                        "Criar banco do jogo", JOptionPane.YES_NO_OPTION);
                if (resposta != JOptionPane.YES_OPTION) return;
                inicializador.criarBanco();
            }

            if (!inicializador.prepararTabelas(false)) {
                int resposta = JOptionPane.showConfirmDialog(parent,
                        "O banco do jogo está sem algumas tabelas. Deseja autorizar a criação delas?",
                        "Preparar banco do jogo", JOptionPane.YES_NO_OPTION);
                if (resposta != JOptionPane.YES_OPTION) return;
                if (!inicializador.prepararTabelas(true)) {
                    throw new IllegalStateException("Nem todas as tabelas do jogo foram criadas.");
                }
            }
            inicializador.cadastrarDadosIniciais();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent,
                    "Não foi possível preparar o banco do jogo. O jogo poderá usar o salvamento local.\n"
                    + e.getMessage(),
                    "Banco do jogo indisponível", JOptionPane.WARNING_MESSAGE);
        }
    }
}
