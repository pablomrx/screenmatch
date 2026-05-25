import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        // FILME 1
        Filme filme01 = new Filme();

        filme01.nome = "Guardiões da Galáxia";
        filme01.anoDeLancamento = 2014;
        filme01.incluidoNoPlano = true;
        filme01.duracaoEmMinutos = 121;

        filme01.avalia(8);
        filme01.avalia(9);
        filme01.avalia(10);

        filme01.exibeFichaTecnica();

        // Filme 2
        Filme filme02 = new Filme();

        filme02.nome = "O poderoso Chefão";
        filme02.anoDeLancamento = 1972;
        filme02.incluidoNoPlano = false;
        filme02.duracaoEmMinutos = 175;

        filme02.avalia(8);
        filme02.avalia(5);
        filme02.avalia(10);

        filme02.exibeFichaTecnica();

        // Filme 3 - Inserido pelo usuário
        Filme filme03 = new Filme();

        System.out.println("\nDigite o nome do filme: ");
        filme03.nome = leitura.nextLine();

        System.out.println("Digite o ano de lançamento: ");
        filme03.anoDeLancamento = leitura.nextInt();

        System.out.println("Este filme está incluido no plano (true ou false): ");
        filme03.incluidoNoPlano = leitura.nextBoolean();

        System.out.println("Digite a duração do filme em minutos: ");
        filme03.duracaoEmMinutos = leitura.nextInt();

        System.out.println("Digite uma nota para o filme: ");
        double nota = leitura.nextDouble();

        filme03.avalia(nota);

        filme03.exibeFichaTecnica();
    }
}
