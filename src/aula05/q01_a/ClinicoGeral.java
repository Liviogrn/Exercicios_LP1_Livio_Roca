package aula05.q01_a;

public class ClinicoGeral extends Medico {
    boolean atendeEmCasa;

    public ClinicoGeral(boolean trabalhaNoHospital, boolean atendeEmCasa) {
        super(trabalhaNoHospital);
        this.atendeEmCasa = atendeEmCasa;
    }

    public void receitar() {
        System.out.println("Clinico geral receitando remedio");
    }

    @Override
    public void tratarPaciente() {
        System.out.println("Clinico geral tratando paciente");
    }
}
