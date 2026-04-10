package aula02.q03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        double nota;
        int quantidade = 0;
        String resposta;

        System.out.println("Bem-vindo ao calculador de média do aluno!");

        do {
            System.out.print("Insira uma nota do aluno: ");
            nota = sc.nextDouble();

            soma += nota;
            quantidade++;

            System.out.print("Deseja inserir outra nota? (Digite 'S' para Sim ou 'N' para Não): ");
            resposta = sc.next();

            switch (resposta.toUpperCase()) {
                case "S":
                    break;

                case "N":
                    break;

                default:
                    System.out.println("Opção inválida! O programa será encerrado.");
                    resposta = "N";
                    break;
            }

        } while (resposta.equalsIgnoreCase("S"));

        double media = soma / quantidade;

        System.out.printf("\nMédia das notas: %.2f\n", media);
        System.out.println("Obrigado por usar o programa!");

        sc.close();
    }
}






