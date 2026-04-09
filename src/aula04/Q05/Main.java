package aula04.Q05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto produto = null;

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE PRODUTO ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Exibir produto");
            System.out.println("3 - Vender produto");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Código: ");
                    int codigo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Tamanho/Peso: ");
                    String tamanho = scanner.nextLine();

                    System.out.print("Cor: ");
                    String cor = scanner.nextLine();

                    System.out.print("Valor: ");
                    double valor = scanner.nextDouble();

                    System.out.print("Quantidade em estoque: ");
                    int quantidade = scanner.nextInt();

                    produto = new Produto(codigo, nome, tamanho, cor, valor, quantidade);
                    System.out.println("Produto cadastrado!");
                    break;

                case 2:
                    if (produto != null) {
                        produto.exibirProduto();
                    } else {
                        System.out.println("Nenhum produto cadastrado!");
                    }
                    break;

                case 3:
                    if (produto != null) {
                        System.out.print("Quantidade para venda: ");
                        int qtd = scanner.nextInt();

                        if (qtd <= produto.getQuantidade()) {

                            double total = produto.calcularTotal(qtd);

                            System.out.println("\nForma de pagamento:");
                            System.out.println("1 - Pix");
                            System.out.println("2 - Espécie");
                            System.out.println("3 - Transferência");
                            System.out.println("4 - Débito");
                            System.out.println("5 - Crédito");
                            int pagamento = scanner.nextInt();

                            switch (pagamento) {
                                case 1:
                                case 3:
                                case 4:
                                    total = produto.aplicarDesconto(total);
                                    System.out.printf("Total com desconto: R$ %.2f\n", total);
                                    produto.vender(qtd);
                                    break;

                                case 2:
                                    total = produto.aplicarDesconto(total);
                                    System.out.printf("Total com desconto: R$ %.2f\n", total);
                                    System.out.print("Valor pago: R$ ");
                                    double pago = scanner.nextDouble();

                                    if (pago >= total) {
                                        double troco = pago - total;
                                        System.out.printf("Troco: R$ %.2f\n", troco);
                                        produto.vender(qtd);
                                    } else {
                                        System.out.println("Valor insuficiente!");
                                    }
                                    break;

                                case 5:
                                    double parcela = total / 3;
                                    System.out.printf("Total: R$ %.2f em 3x de R$ %.2f\n", total, parcela);
                                    produto.vender(qtd);
                                    break;

                                default:
                                    System.out.println("Opção inválida!");
                            }

                        } else {
                            System.out.println("Estoque insuficiente!");
                        }

                    } else {
                        System.out.println("Nenhum produto cadastrado!");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }
}