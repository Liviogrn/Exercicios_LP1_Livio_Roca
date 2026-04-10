package aula02.q02;
import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do funcionário:");
        String nome = sc.nextLine();
        System.out.println("Digite a matrícula do funcionário:");
        int matricula = sc.nextInt();
        System.out.println("Digite o salário do funcionário:");
        double salario = sc.nextDouble();


        double desconto = salario*0.15;
        double salarioliquido = salario-desconto;

        System.out.println("Matricula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Salario bruto: " + salario);
        System.out.println("Desconto INSS: " + desconto);
        System.out.println("Salario líquidio: " + salarioliquido);





    }
}
