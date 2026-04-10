package aula05.q01_a;

public class Main {
    public static void main(String[] args) {
        ClinicoGeral clinico = new ClinicoGeral(true, true);
        Cirurgiao cirurgiao = new Cirurgiao(true);

        System.out.println("Trabalha no hospital: " + clinico.trabalhaNoHospital);
        System.out.println("Atende em casa: " + clinico.atendeEmCasa);
        clinico.tratarPaciente();
        clinico.receitar();
        cirurgiao.tratarPaciente();
        cirurgiao.fazerIncisao();
    }
}
