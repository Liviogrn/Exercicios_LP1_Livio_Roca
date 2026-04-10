package aula05.q01_b;

public class Pedido {
    Cliente cliente;
    Vendedor vendedor;
    String descricao;

    public Pedido(Cliente cliente, Vendedor vendedor, String descricao) {
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.descricao = descricao;
    }
}
