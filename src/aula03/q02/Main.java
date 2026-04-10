package aula03.q02;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

       Aluno a1 = new Aluno();

       System.out.println("Digite o nome do aluno: ");
       a1.nome=input.nextLine();
       System.out.println("Digite a primeira nota do aluno: ");
       a1.nota1=input.nextDouble();
       System.out.println("Digite a segunda nota do aluno: ");
       a1.nota2=input.nextDouble();
       System.out.println("Digite a terceira nota do aluno: ");
       a1.nota3=input.nextDouble();

       double media = (a1.nota1+a1.nota2+a1.nota3) / 3;

        if (media >= 7) {
            System.out.println("Parabéns você foi aprovado e sua média é: " + media);
        }else if (media >4 && media <7) {
            System.out.println("Opa parece que você não atingiu a média, você está na final, pois sua média foi de: " + media);
        }else {
            System.out.println("Você foi reprovado, sua média foi de: " + media);
            }

    }

}
