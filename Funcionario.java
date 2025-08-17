public class Funcionario{
    private String nome;
    private Float salario;
}

public class Gerente extends Funcionario {
    String setor;
}

public class Main {
    public static void main(String[] args) {
        Gerente g = new Gerente();
        
        g.nome = "Gabriel Matos";
        g.salario = 9500.00;
        g.setor = "Administrativo";


        System.out.println("Nome: " + g.nome);
        System.out.println("Salário: R$ " + g.salario);
        System.out.println("Setor: " + g.setor);
    }
}