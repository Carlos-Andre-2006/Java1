package aula04.Q03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto produto = null;

        int opcao;

        do {
            System.out.println("\n=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Exibir detalhes");
            System.out.println("3 - Calcular valor total do estoque");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do produto: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o preço: ");
                    double preco = scanner.nextDouble();

                    System.out.print("Digite a quantidade: ");
                    int quantidade = scanner.nextInt();

                    produto = new Produto(nome, preco, quantidade);
                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2:
                    if (produto != null) {
                        produto.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum produto cadastrado!");
                    }
                    break;

                case 3:
                    if (produto != null) {
                        double total = produto.calcularValorTotal();
                        System.out.printf("Valor total em estoque: R$ %.2f\n", total);
                    } else {
                        System.out.println("Nenhum produto cadastrado!");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }
}
