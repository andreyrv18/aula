public class App {
    public static void main(String[] args) throws Exception {
   
        // poliformismo em ação
        Pessoa[] pessoas = {
            new Aluno("Ana", "111", 1001, 8.0, 7.5  , 9.0),
            new Professor("Armando", "222", "java"  , 5000),
        };

        for (Pessoa p : pessoas) {
            System.out.println(p.apresentar()); // cada um exibe o seu
        }
    }


}
