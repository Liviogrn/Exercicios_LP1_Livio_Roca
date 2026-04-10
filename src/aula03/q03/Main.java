package aula03.q03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtracao");
            System.out.println("3 - Divisao");
            System.out.println("4 - Multiplicacao");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Digite o numero 1: ");
                calculadora.n1 = scanner.nextDouble();
                System.out.print("Digite o numero 2: ");
                calculadora.n2 = scanner.nextDouble();

                switch (opcao) {
                    case 1:
                        System.out.println("Resultado: " + calculadora.somar());
                        break;
                    case 2:
                        System.out.println("Resultado: " + calculadora.subtrair());
                        break;
                    case 3:
                        if (calculadora.n2 == 0) {
                            System.out.println("Nao e possivel dividir por zero.");
                        } else {
                            System.out.println("Resultado: " + calculadora.dividir());
                        }
                        break;
                    case 4:
                        System.out.println("Resultado: " + calculadora.multiplicar());
                        break;
                    default:
                        break;
                }
            } else if (opcao != 0) {
                System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);

        System.out.println("Calculadora encerrada.");
        scanner.close();
    }
}
