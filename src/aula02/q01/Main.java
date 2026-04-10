package aula02.q01;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String r;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Digite seu nome:");
            String nome = sc.nextLine();

            System.out.println("Digite sua idade:");
            int idade = sc.nextInt();
            sc.nextLine();

            System.out.println("Deseja cadastrar outra pessoa?");
            r = sc.nextLine();

        } while (r.equalsIgnoreCase("sim"));

        sc.close();
    }
}