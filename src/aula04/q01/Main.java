package aula04.q01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);

        Produto prod1 = new Produto();
        int opcao;

        do {
            System.out.println("Seja bem-vindo, para:");
            System.out.println("Cadastrar novo produto digite -> 1");
            System.out.println("Realizar uma venda digite -> 2");
            System.out.println("Sair digite -> 0");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastre o nome do produto: ");
                    prod1.setNome(sc2.next());

                    System.out.println("Cadastre a cor do produto: ");
                    prod1.setCor(sc2.next());

                    System.out.println("Cadastre o código do produto: ");
                    prod1.setCodigo(sc.nextInt());

                    System.out.println("Cadastre o preço do produto: ");
                    prod1.setPreco(sc.nextDouble());

                    System.out.println("Cadastre a quantidade do produto: ");
                    prod1.setEstoque(sc.nextInt());

                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2:
                    int cod;
                    int quantidade;
                    double total = 0;

                    System.out.println("Digite o código do produto: ");
                    cod = sc.nextInt();

                    if (cod == prod1.getCodigo()) {
                        System.out.println("Digite a quantidade do produto: ");
                        quantidade = sc.nextInt();

                        if (quantidade > prod1.getEstoque()) {
                            System.out.println("Não há estoque suficiente!");
                        } else {
                            System.out.println("Selecione a forma de pagamento");
                            System.out.println("Pix, Dinheiro ou Débito -> 1");
                            System.out.println("Crédito -> 2");

                            switch (sc.nextInt()) {
                                case 1:
                                    total = prod1.getPreco() * quantidade;
                                    double desconto = total * 0.05;
                                    total = total - desconto;
                                    System.out.println("Total da compra: " + total);
                                    break;

                                case 2:
                                    total = prod1.getPreco() * quantidade;
                                    System.out.println("Total da compra: " + total);
                                    break;

                                default:
                                    System.out.println("Opção de pagamento inválida.");
                            }
                        }
                    } else {
                        System.out.println("Produto não cadastrado.");
                    }
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
        sc2.close();
    }
}