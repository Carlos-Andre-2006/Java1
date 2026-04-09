package aula05.Q01;

public class Main {
    public static void main(String[] args) {

        // TESTE HERANÇA
        ClinicoGeral clinico = new ClinicoGeral(true, true);
        clinico.tratarPaciente();
        clinico.receitar();

        Cirurgiao cirurgiao = new Cirurgiao(true);
        cirurgiao.tratarPaciente();
        cirurgiao.fazerIncisao();

        // TESTE RELACIONAMENTO
        Cliente cliente = new Cliente("João");
        Vendedor vendedor = new Vendedor("Maria");

        Pedido pedido1 = new Pedido(1, cliente, vendedor);
        Pedido pedido2 = new Pedido(2, cliente, vendedor);

        cliente.adicionarPedido(pedido1);
        cliente.adicionarPedido(pedido2);

        vendedor.emitirPedido(pedido1);
        vendedor.emitirPedido(pedido2);

        pedido1.exibirPedido();
        pedido2.exibirPedido();
    }
}