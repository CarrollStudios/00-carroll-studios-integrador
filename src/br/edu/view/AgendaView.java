
package br.edu.visao;

import java.sql.SQLException;
import java.time.LocalDate;

import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import br.edu.controle.AgendaController;
import br.edu.modelo.Categoria;
import br.edu.modelo.Contato;

public class AgendaView {

    private Scanner sc;
    private AgendaController controller;

    public AgendaView(Scanner sc) {
        this.sc = sc;
    }

    public void setController(AgendaController controller) {
        this.controller = controller;
    }

    // MENU PRINCIPAL
    public void iniciar() {

        if (controller == null) {
            System.out.println("Controller não configurado.");
            return;
        }

        int opcao;

        do {
            System.out.println("\n===== AGENDA DE CONTATOS =====");
            System.out.println("1 - Cadastrar contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Pesquisar contato");
            System.out.println("4 - Atualizar contato");
            System.out.println("5 - Excluir contato");
            System.out.println("6 - Alterar favorito");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    executarInclusao();
                    break;

                case 2:
                    mostrarContatos();
                    break;

                case 3:
                    executarPesquisa();
                    break;

                case 4:
                    executarAtualizacao();
                    break;

                case 5:
                    executarExclusao();
                    break;

                case 6:
                    executarFavorito();
                    break;

                case 0:
                    System.out.println("Encerrando agenda...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    // CADASTRAR CONTATO
    public void executarInclusao() {

        System.out.println("\n===== NOVO CONTATO =====");

        Contato contato = lerCamposContato();

        try {
            if (controller.adicionarContato(contato)) {
                mostrarMensagem("Contato cadastrado com sucesso!");
            } else {
                mostrarMensagem(controller.validar(contato));
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro ao cadastrar: " + e.getMessage());
        }
    }

    // LER DADOS DO CONTATO
    private Contato lerCamposContato() {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("E-mail (opcional): ");
        String email = sc.nextLine();

        System.out.print("Aniversário (AAAA-MM-DD ou vazio): ");
        String dataTexto = sc.nextLine();

        LocalDate aniversario = null;

        if (!dataTexto.trim().isEmpty()) {
            try {
                aniversario = LocalDate.parse(dataTexto);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Aniversário ficará vazio.");
            }
        }

        System.out.print("Observação (opcional): ");
        String observacao = sc.nextLine();

        Categoria categoria = lerCategoria();

        System.out.print("É favorito? (s/n): ");
        boolean favorito = sc.nextLine().equalsIgnoreCase("s");

        Contato contato = new Contato(nome, telefone, email);

        contato.setAniversario(aniversario);
        contato.setObservacao(observacao);
        contato.setCategoria(categoria);
        contato.setFavorito(favorito);

        return contato;
    }

    // ESCOLHER CATEGORIA
    private Categoria lerCategoria() {

        System.out.println("Categoria:");
        System.out.println("1 - Família");
        System.out.println("2 - Trabalho");
        System.out.println("3 - Amigos");
        System.out.println("0 - Nenhuma");

        System.out.print("Escolha: ");

        int opcao = lerInteiro();

        switch (opcao) {
            case 1:
                return Categoria.FAMILIA;

            case 2:
                return Categoria.TRABALHO;

            case 3:
                return Categoria.AMIGOS;

            default:
                return null;
        }
    }

    // LISTAR CONTATOS
    public void mostrarContatos() {

        try {
            List<Contato> contatos = controller.listarContatos();

            System.out.println("\n===== CONTATOS =====");

            if (contatos.isEmpty()) {
                System.out.println("Nenhum contato cadastrado.");
                return;
            }

            for (Contato contato : contatos) {
                exibirContato(contato);
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro ao listar contatos: " + e.getMessage());
        }
    }

    // PESQUISAR CONTATO
    public void executarPesquisa() {

        System.out.println("\n===== PESQUISAR CONTATO =====");
        System.out.println("1 - Pesquisar por ID");
        System.out.println("2 - Pesquisar por nome");
        System.out.print("Escolha: ");

        int opcao = lerInteiro();

        try {
            if (opcao == 1) {

                System.out.print("Digite o ID: ");
                int id = lerInteiro();

                Contato contato = controller.pesquisarContatoPorId(id);

                if (contato != null) {
                    exibirContato(contato);
                } else {
                    mostrarMensagem("Contato não encontrado.");
                }

            } else if (opcao == 2) {

                System.out.print("Digite o nome: ");
                String nome = sc.nextLine();

                List<Contato> contatos =
                        controller.pesquisarContatosPorNome(nome);

                if (contatos.isEmpty()) {
                    mostrarMensagem("Nenhum contato encontrado.");
                } else {
                    for (Contato contato : contatos) {
                        exibirContato(contato);
                    }
                }

            } else {
                mostrarMensagem("Opção inválida.");
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro na pesquisa: " + e.getMessage());
        }
    }

    // ATUALIZAR CONTATO
    public void executarAtualizacao() {

        System.out.println("\n===== ATUALIZAR CONTATO =====");

        System.out.print("Digite o ID do contato: ");
        int id = lerInteiro();

        try {
            Contato contato = controller.pesquisarContatoPorId(id);

            if (contato == null) {
                mostrarMensagem("Contato não encontrado.");
                return;
            }

            System.out.println("Informe os novos dados:");

            Contato novosDados = lerCamposContato();

            novosDados.setIdContato(contato.getIdContato());

            if (controller.atualizarContato(novosDados)) {
                mostrarMensagem("Contato atualizado com sucesso!");
            } else {
                mostrarMensagem("Não foi possível atualizar o contato.");
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro ao atualizar: " + e.getMessage());
        }
    }

    // EXCLUIR CONTATO
    public void executarExclusao() {

        System.out.println("\n===== EXCLUIR CONTATO =====");

        System.out.print("Digite o ID do contato: ");
        int id = lerInteiro();

        try {
            Contato contato = controller.pesquisarContatoPorId(id);

            if (contato == null) {
                mostrarMensagem("Contato não encontrado.");
                return;
            }

            exibirContato(contato);

            System.out.print("Confirma a exclusão? (s/n): ");
            String resposta = sc.nextLine();

            if (resposta.equalsIgnoreCase("s")) {

                if (controller.excluirContato(id)) {
                    mostrarMensagem("Contato excluído com sucesso!");
                } else {
                    mostrarMensagem("Não foi possível excluir.");
                }

            } else {
                mostrarMensagem("Exclusão cancelada.");
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro ao excluir: " + e.getMessage());
        }
    }

    // ALTERAR FAVORITO
    public void executarFavorito() {

        System.out.println("\n===== ALTERAR FAVORITO =====");

        System.out.print("Digite o ID do contato: ");
        int id = lerInteiro();

        try {
            Contato contato = controller.pesquisarContatoPorId(id);

            if (contato == null) {
                mostrarMensagem("Contato não encontrado.");
                return;
            }

            boolean novoFavorito = !contato.isFavorito();

            if (controller.alterarFavorito(id, novoFavorito)) {
                mostrarMensagem("Favorito atualizado com sucesso!");
            } else {
                mostrarMensagem("Não foi possível alterar o favorito.");
            }

        } catch (SQLException e) {
            mostrarMensagem("Erro ao alterar favorito: " + e.getMessage());
        }
    }

    // EXIBIR CONTATO
    private void exibirContato(Contato contato) {

        System.out.println("\n----------------------------");
        System.out.println("ID: " + contato.getIdContato());
        System.out.println("Nome: " + contato.getNome());
        System.out.println("Telefone: " + contato.getTelefone());
        System.out.println("E-mail: " + contato.getEmail());
        System.out.println("Aniversário: " + contato.getAniversario());
        System.out.println("Observação: " + contato.getObservacao());
        System.out.println("Categoria: " + contato.getCategoria());
        System.out.println("Favorito: " +
                (contato.isFavorito() ? "Sim" : "Não"));
        System.out.println("----------------------------");
    }

    // LER NÚMERO
    private int lerInteiro() {

        while (true) {
            try {
                int numero = Integer.parseInt(sc.nextLine().trim());
                return numero;
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }

    // MOSTRAR MENSAGEM
    private void mostrarMensagem(String mensagem) {

        if (mensagem == null) {
            mensagem = "Não foi possível realizar a operação.";
        }

        System.out.println(mensagem);
    }
}
