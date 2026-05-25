package Modulo01.exercicio03;

public class Principal {
    public static void main(String[] args) {
        Musica musica01 = new Musica();
        musica01.titulo = "Nuvem negra";
        musica01.artista = "Sant";
        musica01.anoLancamento = 2023;

        musica01.avalia(9.2);
        musica01.avalia(8.4);
        musica01.avalia(7.9);

        musica01.exibirFichaTecnica();
        System.out.printf("Média de avaliações: %.2f%n", musica01.mediaAvaliacoes());
    }
}