package aula04.Q05;

public class Produto {
    private int codigo;
    private String nome;
    private String tamanhoPeso;
    private String cor;
    private double valor;
    private int quantidade;

    public Produto(int codigo, String nome, String tamanhoPeso, String cor, double valor, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.tamanhoPeso = tamanhoPeso;
        this.cor = cor;
        this.valor = valor;
        this.quantidade = quantidade;
    }

    public void exibirProduto() {
        System.out.println("\n=== PRODUTO ===");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Tamanho/Peso: " + tamanhoPeso);
        System.out.println("Cor: " + cor);
        System.out.printf("Valor: R$ %.2f\n", valor);
        System.out.println("Estoque: " + quantidade);
    }

    public void vender(int qtdVendida) {
        if (qtdVendida <= 0) {
            System.out.println("Quantidade inválida!");
        } else if (qtdVendida > quantidade) {
            System.out.println("Estoque insuficiente!");
        } else {
            quantidade -= qtdVendida;
            System.out.println("Venda realizada com sucesso!");
        }
    }

    public double calcularTotal(int qtdVendida) {
        return valor * qtdVendida;
    }

    public double aplicarDesconto(double total) {
        return total * 0.95; // 5% de desconto
    }

    public int getQuantidade() {
        return quantidade;
    }
}