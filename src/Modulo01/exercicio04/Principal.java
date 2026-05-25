package Modulo01.exercicio04;

public class Principal {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        carro01.modelo = "Gol";
        carro01.ano = 2021;
        carro01.cor = "Vermelho";

        carro01.exibirFichaTecnica();
        carro01.idadeDoCarro();
    }
}