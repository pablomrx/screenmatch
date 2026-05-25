package Modulo01.exercicio03;

public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double somaAvaliacoes;
    int numAvaliacoes;

    void exibirFichaTecnica() {
        System.out.println("\n----- Ficha Técnica -----");
        System.out.println("Nome da música: " + titulo);
        System.out.println("Nome do artista: " + artista);
        System.out.println("Ano de lançamento: " + anoLancamento);
        System.out.println("Número de avaliações: " + numAvaliacoes);
    }

    void avalia(double nota) {
        somaAvaliacoes += nota;
        numAvaliacoes++;
    }

    double mediaAvaliacoes() {
        if (numAvaliacoes == 0) {
            return 0;
        }

        return somaAvaliacoes / numAvaliacoes;
    }
}