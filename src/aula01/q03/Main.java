package aula01.q03;

public class Main {
    public static void main(String[] args) {


        double n1 = 5.50;
        double n2 = 3.60;
        double n3 = 2.56;

        double media = (n1+n2+n3)/3;

        if (media >= 7) {
            System.out.println("Parabéns você foi aprovado e sua média é: " + media);
        }else if (media >4 && media <7) {
            System.out.println("Opa parece que você não atingiu a média, você está na final, pois sua média foi de: " + media);
        }else {
            System.out.println("Você foi reprovado, sua média foi de: " + media);
        }
        }
    }

