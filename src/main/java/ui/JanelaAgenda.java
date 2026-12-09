package ui;

import java.awt.Image;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import br.com.carrollstudios.integrador.sessao.SessaoUsuario;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.modelo.Categoria;
import java.sql.SQLException;
import model.Contato;

/** Janela da agenda conectada à conta autenticada. */
public class JanelaAgenda extends JFrame {

    private final SessaoUsuario sessao;
    private final AgendaController controller;
    private TelaInicial telaInicial;

    public JanelaAgenda(SessaoUsuario sessao) {
        super("Agenda de Contatos • Carroll Studios");
        this.sessao = sessao;
        this.controller = new AgendaController(new ContatoDAO(), sessao.getNomeUsuario());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        java.net.URL caminho = getClass().getResource("/images/logo-simbolo.png");
        if (caminho != null) {
            List<Image> icones = new ArrayList<>();
            icones.add(new ImageIcon(caminho).getImage());
            setIconImages(icones);
        }

        telaInicial = new TelaInicial(this);
        trocarTela(telaInicial);
        pack();
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosed(java.awt.event.WindowEvent e) {
                controller.encerrar();
            }
        });
    }

    public SessaoUsuario getSessao() { return sessao; }

    public List<Contato> carregarContatos() {
        List<Contato> resultado = new ArrayList<>();
        try {
            for (br.edu.modelo.Contato original : controller.listarContatos()) {
                resultado.add(paraTela(original));
            }
        } catch (SQLException | RuntimeException e) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível carregar os contatos. Verifique a configuração do MySQL.\n" + e.getMessage(),
                    "Erro na agenda", JOptionPane.ERROR_MESSAGE);
        }
        return resultado;
    }

    private Contato paraTela(br.edu.modelo.Contato original) {
        String aniversario = original.getAniversario() == null ? ""
                : String.format("%02d/%02d", original.getAniversario().getDayOfMonth(),
                        original.getAniversario().getMonthValue());
        Contato contato = new Contato(original.getNome(), original.getTelefone(),
                original.getEmail(), original.getObservacao(), aniversario, original.isFavorito());
        contato.setId(original.getIdContato());
        return contato;
    }

    private br.edu.modelo.Contato paraBanco(Contato tela) {
        br.edu.modelo.Contato contato = new br.edu.modelo.Contato();
        contato.setIdContato(tela.getId());
        contato.setLoginUsuario(sessao.getNomeUsuario());
        contato.setNome(tela.getNome());
        contato.setTelefone(tela.getCelular());
        contato.setEmail(tela.getEmail());
        contato.setObservacao(tela.getObservacao());
        contato.setFavorito(tela.isFavorito());
        String data = tela.getAniversario();
        if (data != null && !data.isBlank()) {
            String[] partes = data.split("/");
            contato.setAniversario(LocalDate.of(2000, Integer.parseInt(partes[1]), Integer.parseInt(partes[0])));
        }
        return contato;
    }

    private void recarregar() {
        telaInicial.recarregar(carregarContatos());
    }

    public void mostrarInicial() {
        telaInicial.atualizar();
        trocarTela(telaInicial);
    }

    public void mostrarNovoContato() { trocarTela(new TelaNovoContato(this)); }
    public void mostrarDetalhes(Contato contato) { trocarTela(new TelaDetalhes(this, contato)); }
    public void mostrarEditar(Contato contato) { trocarTela(new TelaEditarContato(this, contato)); }

    public void perguntarExcluir(Contato contato) {
        setGlassPane(new AvisoExcluir(this, contato));
        getGlassPane().setVisible(true);
    }

    public void fecharAviso() { getGlassPane().setVisible(false); }

    public void salvarNovoContato(Contato novo) {
        try {
            if (!controller.adicionarContato(paraBanco(novo))) {
                throw new SQLException("Os dados do contato não foram aceitos.");
            }
            recarregar();
            mostrarInicial();
        } catch (SQLException | RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível salvar o contato.\n" + e.getMessage(),
                    "Erro na agenda", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void salvarEdicao(Contato antigo, Contato alterado) {
        alterado.setId(antigo.getId());
        try {
            if (!controller.atualizarContato(paraBanco(alterado))) {
                throw new SQLException("O contato não foi atualizado.");
            }
            recarregar();
            mostrarDetalhes(alterado);
        } catch (SQLException | RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível atualizar o contato.\n" + e.getMessage(),
                    "Erro na agenda", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void alterarFavorito(Contato contato) {
        try {
            boolean novoEstado = !contato.isFavorito();
            if (!controller.alterarFavorito(contato.getId(), novoEstado)) {
                throw new SQLException("O favorito não foi atualizado.");
            }
            contato.setFavorito(novoEstado);
            telaInicial.atualizar();
        } catch (SQLException | RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível alterar o favorito.\n" + e.getMessage(),
                    "Erro na agenda", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void excluirContato(Contato contato) {
        fecharAviso();
        try {
            if (!controller.excluirContato(contato.getId())) {
                throw new SQLException("O contato não foi excluído.");
            }
            recarregar();
            mostrarInicial();
        } catch (SQLException | RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível excluir o contato.\n" + e.getMessage(),
                    "Erro na agenda", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void trocarTela(JPanel tela) {
        setContentPane(tela);
        revalidate();
        repaint();
    }
}
