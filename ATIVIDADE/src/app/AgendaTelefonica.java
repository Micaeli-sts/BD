package app;

import dao.ContatoDAO;
import model.Contato;
import java.util.List;
import java.util.Scanner;

public class AgendaTelefonica {

    static Scanner scanner = new Scanner(System.in);
    static ContatoDAO dao = new ContatoDAO();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n==== AGENDA TELEFÔNICA ====");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    static void cadastrar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Número: ");
        String numero = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("UF: ");
        String uf = scanner.nextLine();

        Contato contato = new Contato(nome, numero, cidade, uf);
        dao.salvar(contato);

        System.out.println("Contato salvo com sucesso!");
    }

    static void listar() {
        System.out.println("1. Todos");
        System.out.println("2. Por UF");
        System.out.print("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1) {
            listarTodos();
        } else if (opcao == 2) {
            listarPorUF();
        } else {
            System.out.println("Opção inválida!");
        }
    }

    static void listarTodos() {
        List<Contato> contatos = dao.listarTodos();

        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        for (Contato c : contatos) {
            System.out.println(
                    c.getNome() + " - " +
                    c.getNumero() + " - " +
                    c.getCidade() + " - " +
                    c.getUf()
            );
        }
    }

    static void listarPorUF() {
        System.out.print("Digite a UF: ");
        String uf = scanner.nextLine();

        List<Contato> contatos = dao.listarPorUF(uf);

        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato encontrado.");
            return;
        }

        for (Contato c : contatos) {
            System.out.println(
                    c.getNome() + " - " +
                    c.getNumero() + " - " +
                    c.getCidade() + " - " +
                    c.getUf()
            );
        }
    }
}
