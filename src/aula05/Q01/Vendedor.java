package aula05.Q01;

import java.util.ArrayList;
import java.util.List;

public class Vendedor {
    private String nome;
    private List<Pedido> pedidos;

    public Vendedor(String nome) {
        this.nome = nome;
        this.pedidos = new ArrayList<>();
    }

    public void emitirPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public String getNome() {
        return nome;
    }
}
