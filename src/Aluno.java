// Sub classe aluno

public class Aluno extends Pessoa {

    private int matricula;
    private double nota1, nota2, nota3;

    public Aluno(String nome, String cpf, int mat, double n1, double n2, double n3) {
        super(nome, cpf); // chama a construtor pessoas
        this.matricula = mat;
        this.nota1 = n1;
        this.nota2 = n2;
        this.nota3 = n3;

    }

    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    @Override
    public String apresentar(){
        return String.format("Aluno [%04d]: %s | Média: %.1f", matricula, getNome(), calcularMedia());
    }
}
