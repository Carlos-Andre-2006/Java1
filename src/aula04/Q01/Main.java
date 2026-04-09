package aula04.Q01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char opcao;

        do {
            System.out.print("Digite a matrícula: ");
            int matricula = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o salário bruto: ");
            double salarioBruto = scanner.nextDouble();

            Funcionario funcionario = new Funcionario(matricula, nome, salarioBruto);

            funcionario.exibirContracheque();

            System.out.print("\nDeseja cadastrar outro funcionário? (S/N): ");
            opcao = scanner.next().toUpperCase().charAt(0);

        } while (opcao == 'S');

        System.out.println("Programa encerrado!");
        scanner.close();
    }
}
