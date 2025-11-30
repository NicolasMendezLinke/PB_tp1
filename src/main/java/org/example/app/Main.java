package org.example.app;

import org.example.service.FuncionarioService;
import org.example.service.SupervisorService;
import org.example.view.FuncionarioView;
import org.example.view.SupervisorView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FuncionarioView funcionarioView = new FuncionarioView(new FuncionarioService());
        SupervisorView supervisorView = new SupervisorView(new SupervisorService());
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nTerminal C.R.U.D");
            System.out.println("1 = Funcionários");
            System.out.println("2 = Supervisores");
            System.out.println("0 = Sair");
            System.out.print("Selecione uma opção: ");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> funcionarioView.menu();
                case 2 -> supervisorView.menu();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
