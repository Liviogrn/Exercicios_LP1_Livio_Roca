package aula03.q01;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Funcionario p1 = new Funcionario ();


        System.out.println("Digite o nome do funcionario: ");
        p1.nome = sc.nextLine();

        System.out.println("Digite a matrícula do funcionário: ");
        p1.matricula = sc.nextInt();

        System.out.println( "Digite o salário bruto: ");
        p1.salariobruto = sc.nextDouble();

        double deducao = p1.salariobruto * 0.15;
        double salarioliquido = p1.salariobruto - deducao;

        System.out.println("Segue o contra-cheque "+ p1.matricula);
        System.out.println("---------");
        System.out.println("Nome: "+p1.nome);
        System.out.println("Salário Bruto: "+p1.salariobruto);
        System.out.println("Dedução do INSS: "+deducao);
        System.out.println("Salário liquído: "+salarioliquido);




    }
}
