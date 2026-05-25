package Modulo02.exercicio02;

public class Principal {
    public static void main(String[] args) {
        IdadePessoa pessoa01 = new IdadePessoa();
        pessoa01.setNome("Luigy");
        pessoa01.setIdade(32);

        IdadePessoa pessoa02 = new IdadePessoa();
        pessoa02.setNome("Camila");
        pessoa02.setIdade(20);

        System.out.println(pessoa01.getNome() + " tem " + pessoa01.getIdade() + " anos.");
        pessoa01.verificarIdade();

        System.out.println(pessoa02.getNome() + " tem " + pessoa02.getIdade() + " anos.");
        pessoa02.verificarIdade();
    }
}