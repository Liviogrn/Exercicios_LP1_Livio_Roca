package aula05.q01_b;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    String nome;
    List<Pedido> pedidos;

    public Cliente(String nome) {
        this.nome = nome;
        this.pedidos = new ArrayList<>();
    }

    void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }
}
