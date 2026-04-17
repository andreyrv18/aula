// Sub classe professor
public class Professor extends Pessoa {
    private String disciplina;
    private double salario;

    public Professor(String nome, String cpf, String disc, double sal) {
        super(nome, cpf);
        this.disciplina = disc;
        this.salario = sal;
    }

    @Override
    public String apresentar(){
        return "Prof: "+ getNome() + " | " + disciplina;
    }

}