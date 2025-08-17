public class Pessoa {
    String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }
}

public class Aluno extends Pessoa {
    String matricula;

    public Aluno(String nome, String matricula) {
        super(nome); 
        this.matricula = matricula;
    }
}

public class Main {
    public static void main(String[] args) {
        Aluno a = new Aluno("Gabriel", "2025A123");

        System.out.println("Nome: " + a.nome);
        System.out.println("Matrícula: " + a.matricula);
    }
}
