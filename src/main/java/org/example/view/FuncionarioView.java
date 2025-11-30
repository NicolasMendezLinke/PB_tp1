package org.example.view;

import org.example.model.Funcionario;
import org.example.service.FuncionarioService;

import java.util.Scanner;

public class FuncionarioView {
    private final FuncionarioService service;
    private final Scanner scanner = new Scanner(System.in);

    public FuncionarioView(FuncionarioService service) {
        this.service = service;
    }

    public void menu() {
        while (true) {
            System.out.println("\nC.R.U.D Funcionários");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
                case 5 -> remover();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void cadastrar() {
        System.out.print("ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Salário: ");
        double salario = scanner.nextDouble();
        service.cadastrar(new Funcionario(id, nome, salario));
    }

    private void listar() {
        service.listar().forEach(System.out::println);
    }

    private void buscar() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        System.out.println(service.buscar(id));
    }

    private void atualizar() {
        System.out.print("ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Novo Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo Salário: ");
        double salario = scanner.nextDouble();
        service.atualizar(new Funcionario(id, nome, salario));
    }

    private void remover() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        service.remover(id);
    }
}

