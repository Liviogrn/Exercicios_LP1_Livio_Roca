package aula05.q01_b;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Joao");
        Vendedor vendedor = new Vendedor("Maria");
        Pedido pedido = vendedor.emitirPedido(cliente, "Pedido de exemplo");

        System.out.println("Cliente do pedido: " + pedido.cliente.nome);
        System.out.println("Vendedor do pedido: " + pedido.vendedor.nome);
        System.out.println("Descricao do pedido: " + pedido.descricao);
        System.out.println("Pedidos do cliente: " + cliente.pedidos.size());
        System.out.println("Pedidos emitidos pelo vendedor: " + vendedor.pedidosEmitidos.size());
    }
}
