package aula05.q01_b;

import java.util.ArrayList;
import java.util.List;

public class Vendedor {
    String nome;
    List<Pedido> pedidosEmitidos;

    public Vendedor(String nome) {
        this.nome = nome;
        this.pedidosEmitidos = new ArrayList<>();
    }

    public Pedido emitirPedido(Cliente cliente, String descricao) {
        Pedido pedido = new Pedido(cliente, this, descricao);
        pedidosEmitidos.add(pedido);
        cliente.adicionarPedido(pedido);
        return pedido;
    }
}
