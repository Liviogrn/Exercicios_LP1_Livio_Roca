package aula01.q04;

public class Main {
    public static void main(String[] args) {

        double salario = 900;
        double desconto = 0;

        if(salario <= 900) {
            System.out.println("Você é isento de IR");
        }else if(salario > 900 && salario <= 1500) {
            desconto = salario * 0.05;
            double salarioliquido = salario - desconto;
            System.out.println("Você contibui para o IR com 5% do seu salário que é: " + desconto + " , e o seu salário liquido é de: " + salarioliquido);
        }else if(salario > 1500 && salario <= 2500) {
            desconto = salario * 0.1;
            double salarioliquido = salario - desconto;
            System.out.println("Você contibui para o IR com 10% do seu salário que é: " + desconto + " , seu salário liquido é de: " + salarioliquido);
        }else if(salario > 2500) {
            desconto = salario * 0.2;
            double salarioliquido = salario - desconto;
            System.out.println("Você contibui para o IR com 20% do seu salário que é: " + desconto + " , seu salário liquido é de: " + salarioliquido);
        }
    }
}
