public class Filme {
    String nome;
    int anoDeLancamento;
    boolean incluidoNoPlano;
    double somaDasAvaliacoes;
    int totalDeAvaliacoes;
    int duracaoEmMinutos;

    void exibeFichaTecnica() {
        System.out.println("\n----- Ficha Técnica -----");
        System.out.println("Nome do filme: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Incluído no plano: " + (incluidoNoPlano ? "Sim" : "Não"));
        System.out.printf("Média das avaliações:  %.2f\n", obterMedia());
        System.out.println("Total de avaliações: " + totalDeAvaliacoes);
        System.out.println("Duração em minutos: " + duracaoEmMinutos);
    }

    void avalia(double nota) {
        somaDasAvaliacoes += nota;
        totalDeAvaliacoes++;
    }

    double obterMedia() {
        if (totalDeAvaliacoes == 0) {
            return 0;
        }

        return somaDasAvaliacoes / totalDeAvaliacoes;
    }
}