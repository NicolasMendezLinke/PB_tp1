package org.example.view;

import org.example.model.Supervisor;
import org.example.service.SupervisorService;

import java.util.Scanner;

public class SupervisorView {
    private final SupervisorService service;
    private final Scanner scanner = new Scanner(System.in);

    public SupervisorView(SupervisorService service) {
        this.service = service;
    }

    public void menu() {
        while (true) {
            System.out.println("\nC.R.U.D Supervisores");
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
        double salario = scanner.nextDouble(); scanner.nextLine();
        System.out.print("Departamento: ");
        String departamento = scanner.nextLine();
        service.cadastrar(new Supervisor(id, nome, salario, departamento));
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
        double salario = scanner.nextDouble(); scanner.nextLine();
        System.out.print("Novo Departamento: ");
        String departamento = scanner.nextLine();
        service.atualizar(new Supervisor(id, nome, salario, departamento));
    }

    private void remover() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        service.remover(id);
    }
}

